package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Bookshop;
import com.juanmajt.paginas_vivas.exception.BookshopExistsAlreadyException;
import com.juanmajt.paginas_vivas.repository.BookshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookshopService {

    @Autowired
    private BookshopRepository bookshopRepository;

    public Bookshop addBookshop(Bookshop bookshop) throws BookshopExistsAlreadyException {
        Bookshop existingBookshop = bookshopRepository.findByName(bookshop.getName());
        if (existingBookshop != null) {
            throw new BookshopExistsAlreadyException();
        }
        return bookshopRepository.save(bookshop);
    }

}

