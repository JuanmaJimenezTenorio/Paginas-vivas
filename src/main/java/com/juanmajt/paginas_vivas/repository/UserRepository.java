package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    User findByEmail(String email);

    @Query("""
        SELECT user
        FROM User user
        WHERE (:booksPerMonth IS NULL OR user.booksPerMonth >= :booksPerMonth)
            AND (:banned IS NULL OR user.banned = :banned)
            AND (:onPropertyBooks IS NULL OR user.onPropertyBooks >= :onPropertyBooks)
        """)
    List<User> findWithFilters(
            @Param("booksPerMonth") Float booksPerMonth,
            @Param("banned") Boolean banned,
            @Param("onPropertyBooks") Integer onPropertyBooks
    );
}
