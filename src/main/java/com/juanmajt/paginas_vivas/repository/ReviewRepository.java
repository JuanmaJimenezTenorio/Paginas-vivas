package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Review;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends CrudRepository<Review, Long> {

    List<Review> findByBookId(Long bookId);
    List<Review> findByUserId(Long userId);

    @Query("""
        SELECT review
        FROM Review review
        WHERE (:readingDays IS NULL OR review.readingDays >= :readingDays)
            AND (:rate IS NULL OR review.rate >= :rate)
            AND (:containSpoilers IS NULL OR review.containSpoilers = :containSpoilers)
        """)
    List<Review> findWithFilters(
            @Param("readingDays") Integer readingDays,
            @Param("rate") Float rate,
            @Param("containSpoilers") Boolean containSpoilers
    );

    @Query("""
        SELECT review
        FROM Review review
        WHERE review.user.id = :userId
          AND (:rate IS NULL OR review.rate >= :rate)
          AND (:containSpoilers IS NULL OR review.containSpoilers = :containSpoilers)
        """)
    List<Review> findByUserIdWithFilters(
            @Param("userId") Long userId,
            @Param("rate") Float rate,
            @Param("containSpoilers") Boolean containSpoilers
    );
}
