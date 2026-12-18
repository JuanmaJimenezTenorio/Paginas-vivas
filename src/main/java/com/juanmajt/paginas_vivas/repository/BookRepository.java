package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {

    Book findByTitle(String title);
}
