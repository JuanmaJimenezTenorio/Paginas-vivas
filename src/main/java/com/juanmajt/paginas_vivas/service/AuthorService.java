package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Author;
import com.juanmajt.paginas_vivas.dto.AuthorInDTO;
import com.juanmajt.paginas_vivas.dto.AuthorOutDTO;
import com.juanmajt.paginas_vivas.exception.AuthorExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.AuthorHasBookException;
import com.juanmajt.paginas_vivas.exception.AuthorNotFoundException;
import com.juanmajt.paginas_vivas.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public List<AuthorOutDTO> getAllAuthors(Boolean alive, Integer bookQuantity, Float pagesPerBook) {
        List<Author> authors = authorRepository.findWithFilters(alive, bookQuantity, pagesPerBook);
        List<AuthorOutDTO> result = new ArrayList<>();
        for (Author author : authors) {
            AuthorOutDTO dto = new AuthorOutDTO();
            dto.setId(author.getId());
            dto.setFullNameAuthor(author.getFullNameAuthor());
            dto.setLanguage(author.getLanguage());
            dto.setBirthDateAuthor(author.getBirthDateAuthor());
            dto.setBookQuantity(author.getBookQuantity());
            dto.setPagesPerBook(author.getPagesPerBook());
            dto.setAlive(author.getAlive());
            result.add(dto);
        }
        return result;
    }

    public AuthorOutDTO getAuthorById(Long authorId) throws AuthorNotFoundException {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(AuthorNotFoundException::new);
        return toAuthorOutDTO(author);
    }

    public AuthorOutDTO addAuthor(AuthorInDTO authorInDTO) throws AuthorExistsAlreadyException {
        Author existingAuthor = authorRepository.findByFullNameAuthor(authorInDTO.getFullNameAuthor());
        if (existingAuthor != null) {
            throw new AuthorExistsAlreadyException();
        }

        Author author = new Author();
        author.setFullNameAuthor(authorInDTO.getFullNameAuthor());
        author.setBirthDateAuthor(authorInDTO.getBirthDateAuthor());
        author.setLanguage(authorInDTO.getLanguage());
        author.setAlive(authorInDTO.getAlive() != null ? authorInDTO.getAlive() : true);
        author.setBookQuantity(0);
        author.setPagesPerBook(0f);

        Author newAuthor = authorRepository.save(author);

        return toAuthorOutDTO(newAuthor);
    }

    public void  deleteAuthor(Long authorId) throws AuthorNotFoundException, AuthorHasBookException {
        Author author = authorRepository.findById(authorId).orElseThrow(AuthorNotFoundException::new);
        if (author.getBooks() != null && !author.getBooks().isEmpty()) {
            throw new AuthorHasBookException();
        }
        authorRepository.delete(author);
    }

    public AuthorOutDTO updateAuthor(Long authorId, AuthorInDTO authorInDTO)
            throws AuthorNotFoundException, AuthorExistsAlreadyException {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(AuthorNotFoundException::new);

        Author existingAuthor = authorRepository.findByFullNameAuthor(authorInDTO.getFullNameAuthor());
        if (existingAuthor != null && !existingAuthor.getId().equals(authorId)) {
            throw new AuthorExistsAlreadyException();
        }

        author.setFullNameAuthor(authorInDTO.getFullNameAuthor());
        author.setBirthDateAuthor(authorInDTO.getBirthDateAuthor());
        author.setLanguage(authorInDTO.getLanguage());
        if (authorInDTO.getAlive() != null) {
            author.setAlive(authorInDTO.getAlive());
        }

        Author updatedAuthor = authorRepository.save(author);
        return toAuthorOutDTO(updatedAuthor);
    }

    private AuthorOutDTO toAuthorOutDTO(Author author) {
        AuthorOutDTO authorOutDTO = new AuthorOutDTO();
        authorOutDTO.setId(author.getId());
        authorOutDTO.setFullNameAuthor(author.getFullNameAuthor());
        authorOutDTO.setLanguage(author.getLanguage());
        authorOutDTO.setBirthDateAuthor(author.getBirthDateAuthor());
        authorOutDTO.setBookQuantity(author.getBookQuantity());
        authorOutDTO.setPagesPerBook(author.getPagesPerBook());
        authorOutDTO.setAlive(author.getAlive());
        return authorOutDTO;
    }
}
