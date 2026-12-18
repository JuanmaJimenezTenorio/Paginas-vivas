package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Author;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends CrudRepository<Author, Long> {

    Author findByFullNameAuthor(String fullNameAuthor);
}
