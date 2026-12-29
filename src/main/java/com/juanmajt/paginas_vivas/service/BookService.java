package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Author;
import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.domain.Publisher;
import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.dto.BookInDTO;
import com.juanmajt.paginas_vivas.dto.BookOutDTO;
import com.juanmajt.paginas_vivas.exception.AuthorNotFoundException;
import com.juanmajt.paginas_vivas.exception.BookExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.PublisherNotFoundException;
import com.juanmajt.paginas_vivas.repository.AuthorRepository;
import com.juanmajt.paginas_vivas.repository.BookRepository;
import com.juanmajt.paginas_vivas.repository.PublisherRepository;
import com.juanmajt.paginas_vivas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private PublisherRepository publisherRepository;
    @Autowired
    private UserRepository userRepository;

    public List<BookOutDTO> getAllBooks(Float rate, Boolean isNew, Integer pageNumber) {
        List<Book> books = bookRepository.findWithFilters(rate, isNew, pageNumber);
        return toBookOutDTOList(books);
    }

    public BookOutDTO getBookById(Long bookId) throws BookNotFoundException {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(BookNotFoundException::new);
        return toBookOutDTO(book);
    }

    public List<BookOutDTO> getBooksByAuthor(Long authorId, Float rate, Boolean isNew)
            throws AuthorNotFoundException {
        authorRepository.findById(authorId).orElseThrow(AuthorNotFoundException::new);
        List<Book> books = bookRepository.findByAuthorIdWithFilters(authorId, rate, isNew);
        return toBookOutDTOList(books);
    }

    public List<BookOutDTO> getBooksByPublisher(Long publisherId, Float rate, Boolean isNew)
            throws PublisherNotFoundException {
        publisherRepository.findById(publisherId).orElseThrow(PublisherNotFoundException::new);
        List<Book> books = bookRepository.findByPublisherIdWithFilters(publisherId, rate, isNew);
        return toBookOutDTOList(books);
    }

    @Transactional
    public BookOutDTO addBook(BookInDTO bookInDTO)
            throws BookExistsAlreadyException, AuthorNotFoundException, PublisherNotFoundException {
        Book existingBook = bookRepository.findByTitle(bookInDTO.getTitle());
        if (existingBook != null) {
            throw new BookExistsAlreadyException();
        }

        Author author = authorRepository.findById(bookInDTO.getAuthorId())
                .orElseThrow(AuthorNotFoundException::new);
        Publisher publisher = publisherRepository.findById(bookInDTO.getPublisherId())
                .orElseThrow(PublisherNotFoundException::new);

        Book book = new Book();
        book.setTitle(bookInDTO.getTitle());
        book.setPageNumber(bookInDTO.getPageNumber());
        book.setReleaseDate(bookInDTO.getReleaseDate());
        book.setISBN(bookInDTO.getISBN());
        book.setIsNew(bookInDTO.getIsNew() != null ? bookInDTO.getIsNew() : false);
        book.setRate(0f);
        book.setAuthor(author);
        book.setPublisher(publisher);

        Book newBook = bookRepository.save(book);

        recalculateAuthorStats(author);

        return toBookOutDTO(newBook);
    }

    @Transactional
    public void deleteBook(Long bookId) throws BookNotFoundException {
        Book book = bookRepository.findById(bookId).orElseThrow(BookNotFoundException::new);
        Author author = book.getAuthor();

        if (book.getUsers() != null) {
            for (User user : new ArrayList<>(book.getUsers())) {
                user.getOnPropertyBooksList().remove(book);
                user.setOnPropertyBooks(user.getOnPropertyBooksList().size());
                userRepository.save(user);
            }
            book.getUsers().clear();
        }

        bookRepository.delete(book);

        if (author != null) {
            recalculateAuthorStats(author);
        }
    }

    @Transactional
    public BookOutDTO updateBook(Long bookId, BookInDTO bookInDTO) throws BookNotFoundException,
            BookExistsAlreadyException, AuthorNotFoundException, PublisherNotFoundException {
        Book book = bookRepository.findById(bookId).orElseThrow(BookNotFoundException::new);

        Book existingBook = bookRepository.findByTitle(bookInDTO.getTitle());
        if (existingBook != null && !existingBook.getId().equals(bookId)) {
            throw new BookExistsAlreadyException();
        }

        Author previousAuthor = book.getAuthor();
        Author newAuthor = authorRepository.findById(bookInDTO.getAuthorId())
                .orElseThrow(AuthorNotFoundException::new);
        Publisher publisher = publisherRepository.findById(bookInDTO.getPublisherId())
                .orElseThrow(PublisherNotFoundException::new);

        book.setTitle(bookInDTO.getTitle());
        book.setPageNumber(bookInDTO.getPageNumber());
        book.setReleaseDate(bookInDTO.getReleaseDate());
        book.setISBN(bookInDTO.getISBN());
        if (bookInDTO.getIsNew() != null) {
            book.setIsNew(bookInDTO.getIsNew());
        }
        book.setAuthor(newAuthor);
        book.setPublisher(publisher);

        Book updatedBook = bookRepository.save(book);

        if (previousAuthor != null) {
            recalculateAuthorStats(previousAuthor);
        }
        if (previousAuthor == null || !previousAuthor.getId().equals(newAuthor.getId())) {
            recalculateAuthorStats(newAuthor);
        }

        return toBookOutDTO(updatedBook);
    }

    private void recalculateAuthorStats(Author author) {
        List<Book> authorBooks = bookRepository.findByAuthorId(author.getId());
        int count = authorBooks.size();
        author.setBookQuantity(count);

        if (count == 0) {
            author.setPagesPerBook(0f);
        } else {
            int totalPages = 0;
            for (Book b : authorBooks) {
                if (b.getPageNumber() != null) {
                    totalPages += b.getPageNumber();
                }
            }
            author.setPagesPerBook((float) totalPages / count);
        }
        authorRepository.save(author);
    }

    private List<BookOutDTO> toBookOutDTOList(List<Book> books) {
        List<BookOutDTO> result = new ArrayList<>();
        for (Book book : books) {
            BookOutDTO dto = new BookOutDTO();
            dto.setId(book.getId());
            dto.setTitle(book.getTitle());
            dto.setISBN(book.getISBN());
            dto.setPageNumber(book.getPageNumber());
            dto.setReleaseDate(book.getReleaseDate());
            dto.setRate(book.getRate());
            dto.setIsNew(book.getIsNew());
            dto.setAuthorId(book.getAuthor() != null ? book.getAuthor().getId() : null);
            dto.setPublisherId(book.getPublisher() != null ? book.getPublisher().getId() : null);
            result.add(dto);
        }
        return result;
    }

    private BookOutDTO toBookOutDTO(Book book) {
        BookOutDTO bookOutDTO = new BookOutDTO();
        bookOutDTO.setId(book.getId());
        bookOutDTO.setTitle(book.getTitle());
        bookOutDTO.setISBN(book.getISBN());
        bookOutDTO.setPageNumber(book.getPageNumber());
        bookOutDTO.setReleaseDate(book.getReleaseDate());
        bookOutDTO.setRate(book.getRate());
        bookOutDTO.setIsNew(book.getIsNew());
        bookOutDTO.setAuthorId(book.getAuthor() != null ? book.getAuthor().getId() : null);
        bookOutDTO.setPublisherId(book.getPublisher() != null ? book.getPublisher().getId() : null);
        return bookOutDTO;
    }
}
