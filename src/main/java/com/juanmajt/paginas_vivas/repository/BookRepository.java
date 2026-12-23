package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Book;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {

    List<Book> findByAuthorId(Long authorId);
    Book findByTitle(String title);
    List<Book> findByPublisherId(Long publisherId);

    @Query("""
        SELECT book
        FROM Book book
        WHERE (:rate IS NULL OR book.rate >= :rate)
            AND (:isNew IS NULL OR book.isNew = :isNew)
            AND (:pageNumber IS NULL OR book.pageNumber >= :pageNumber)
        """)
    List<Book> findWithFilters(
            @Param("rate") Float rate,
            @Param("isNew") Boolean isNew,
            @Param("pageNumber") Integer pageNumber
    );

    @Query("""
    SELECT book
    FROM Book book
    WHERE book.author.id = :authorId
        AND (:rate IS NULL OR book.rate >= :rate)
        AND (:isNew IS NULL OR book.isNew = :isNew)
    """)
    List<Book> findByAuthorIdWithFilters(
            @Param("authorId") Long authorId,
            @Param("rate") Float rate,
            @Param("isNew") Boolean isNew
    );

    @Query("""
    SELECT book
    FROM Book book
    WHERE book.publisher.id = :publisherId
        AND (:rate IS NULL OR book.rate >= :rate)
        AND (:isNew IS NULL OR book.isNew = :isNew)
    """)
    List<Book> findByPublisherIdWithFilters(
            @Param("publisherId") Long publisherId,
            @Param("rate") Float rate,
            @Param("isNew") Boolean isNew
    );
}
