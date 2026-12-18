package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Author;
import com.juanmajt.paginas_vivas.exception.AuthorExistsAlreadyException;
import com.juanmajt.paginas_vivas.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // TODO GETALL Y BY ID

    public Author addAuthor(Author author) throws AuthorExistsAlreadyException {
        Author existingAuthor = authorRepository.findByFullNameAuthor(author.getFullNameAuthor());
        if (existingAuthor != null) {
            throw new AuthorExistsAlreadyException();
        }

        Author newAuthor = authorRepository.save(author);
        return newAuthor;
    }
}
