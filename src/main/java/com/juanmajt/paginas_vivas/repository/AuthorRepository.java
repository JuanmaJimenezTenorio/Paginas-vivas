package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Author;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends CrudRepository<Author, Long> {

    Author findByFullNameAuthor(String fullNameAuthor);

    @Query("""
        SELECT author
        FROM Author author
        WHERE (:alive IS NULL OR author.alive = :alive)
            AND (:bookQuantity IS NULL OR author.bookQuantity >= :bookQuantity)
            AND (:pagesPerBook IS NULL OR author.pagesPerBook >= :pagesPerBook)
        """)
    List<Author> findWithFilters(
            @Param("alive") Boolean alive,
            @Param("bookQuantity") Integer bookQuantity,
            @Param("pagesPerBook") Float pagesPerBook
    );
}
