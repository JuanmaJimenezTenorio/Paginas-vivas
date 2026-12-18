package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.exception.BookExistsAlreadyException;
import com.juanmajt.paginas_vivas.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book addBook(Book book) throws BookExistsAlreadyException {
        Book existingBook = bookRepository.findByTitle(book.getTitle());
        if (existingBook != null) {
            throw new BookExistsAlreadyException();
        }
        return bookRepository.save(book);
    }
}
