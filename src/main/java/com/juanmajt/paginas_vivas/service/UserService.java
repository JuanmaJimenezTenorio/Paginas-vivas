package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.dto.BookOutDTO;
import com.juanmajt.paginas_vivas.dto.UserInDTO;
import com.juanmajt.paginas_vivas.dto.UserOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.UserExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.repository.BookRepository;
import com.juanmajt.paginas_vivas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookRepository bookRepository;

    public List<UserOutDTO> getAllUsers(Float booksPerMonth, Boolean banned, Integer onPropertyBooks) {
        List<User> users = userRepository.findWithFilters(booksPerMonth, banned, onPropertyBooks);
        List<UserOutDTO> result = new ArrayList<>();
        for (User user : users) {
            UserOutDTO dto = new UserOutDTO();
            dto.setId(user.getId());
            dto.setFullNameUser(user.getFullNameUser());
            dto.setEmail(user.getEmail());
            dto.setBooksPerMonth(user.getBooksPerMonth());
            dto.setBanned(user.getBanned());
            dto.setBirthDateUser(user.getBirthDateUser());
            dto.setOnPropertyBooks(user.getOnPropertyBooks());
            result.add(dto);
        }
        return result;
    }

    public UserOutDTO getUserById(Long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        return toUserOutDTO(user);
    }

    public UserOutDTO addUser(UserInDTO userInDTO) throws UserExistsAlreadyException {
        User existingUser = userRepository.findByEmail(userInDTO.getEmail());
        if (existingUser != null) {
            throw new UserExistsAlreadyException();
        }

        User user = new User();
        user.setFullNameUser(userInDTO.getFullNameUser());
        user.setEmail(userInDTO.getEmail());
        user.setBooksPerMonth(userInDTO.getBooksPerMonth());
        user.setBanned(userInDTO.getBanned() != null ? userInDTO.getBanned() : false);
        user.setBirthDateUser(userInDTO.getBirthDateUser());
        user.setOnPropertyBooks(0);

        User newUser = userRepository.save(user);

        return toUserOutDTO(newUser);
    }

    public void  deleteUser(Long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

    public UserOutDTO updateUser(Long userId, UserInDTO userInDTO)
            throws UserNotFoundException, UserExistsAlreadyException {
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);

        User existingUser = userRepository.findByEmail(userInDTO.getEmail());
        if (existingUser != null && !existingUser.getId().equals(userId)) {
            throw new UserExistsAlreadyException();
        }

        user.setFullNameUser(userInDTO.getFullNameUser());
        user.setEmail(userInDTO.getEmail());
        user.setBooksPerMonth(userInDTO.getBooksPerMonth());
        if (userInDTO.getBanned() != null) {
            user.setBanned(userInDTO.getBanned());
        }
        user.setBirthDateUser(userInDTO.getBirthDateUser());

        User updatedUser = userRepository.save(user);
        return toUserOutDTO(updatedUser);
    }


    public List<BookOutDTO> getUserBooks(Long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        List<Book> books = user.getOnPropertyBooksList();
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

    @Transactional
    public void addBookToUser(Long userId, Long bookId)
            throws UserNotFoundException, BookNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        Book book = bookRepository.findById(bookId)
                .orElseThrow(BookNotFoundException::new);

        if (!user.getOnPropertyBooksList().contains(book)) {
            user.getOnPropertyBooksList().add(book);
            user.setOnPropertyBooks(user.getOnPropertyBooksList().size());
            userRepository.save(user);
        }
    }

    @Transactional
    public void deleteBookFromUser(Long userId, Long bookId)
            throws UserNotFoundException, BookNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        Book book = bookRepository.findById(bookId)
                .orElseThrow(BookNotFoundException::new);

        if (user.getOnPropertyBooksList().remove(book)) {
            user.setOnPropertyBooks(user.getOnPropertyBooksList().size());
            userRepository.save(user);
        }
    }

    private UserOutDTO toUserOutDTO(User user) {
        UserOutDTO userOutDTO = new UserOutDTO();
        userOutDTO.setId(user.getId());
        userOutDTO.setFullNameUser(user.getFullNameUser());
        userOutDTO.setEmail(user.getEmail());
        userOutDTO.setBooksPerMonth(user.getBooksPerMonth());
        userOutDTO.setBanned(user.getBanned());
        userOutDTO.setBirthDateUser(user.getBirthDateUser());
        userOutDTO.setOnPropertyBooks(user.getOnPropertyBooks());
        return userOutDTO;
    }
}
