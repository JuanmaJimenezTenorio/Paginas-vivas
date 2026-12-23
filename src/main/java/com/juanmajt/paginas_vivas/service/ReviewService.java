package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.domain.Review;
import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.dto.ReviewInDTO;
import com.juanmajt.paginas_vivas.dto.ReviewOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.ReviewNotFoundException;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.repository.BookRepository;
import com.juanmajt.paginas_vivas.repository.ReviewRepository;
import com.juanmajt.paginas_vivas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookRepository bookRepository;

    public List<ReviewOutDTO> getAllReviews(Integer readingDays, Float rate, Boolean containSpoilers) {
        List<Review> reviews = reviewRepository.findWithFilters(readingDays, rate, containSpoilers);
        return toReviewOutDTOList(reviews);
    }

    public ReviewOutDTO getReviewById(Long reviewId) throws ReviewNotFoundException {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(ReviewNotFoundException::new);
        return toReviewOutDTO(review);
    }

    public List<ReviewOutDTO> getReviewsByUser(Long userId, Float rate, Boolean containSpoilers)
            throws UserNotFoundException {
        userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        List<Review> reviews = reviewRepository.findByUserIdWithFilters(userId, rate, containSpoilers);
        return toReviewOutDTOList(reviews);
    }

    public List<ReviewOutDTO> getReviewsByBook(Long bookId) throws BookNotFoundException {
        bookRepository.findById(bookId).orElseThrow(BookNotFoundException::new);
        List<Review> reviews = reviewRepository.findByBookId(bookId);
        return toReviewOutDTOList(reviews);
    }

    @Transactional
    public ReviewOutDTO addReview(Long bookId, ReviewInDTO reviewInDTO)
            throws UserNotFoundException, BookNotFoundException {
        Book book = bookRepository.findById(bookId).orElseThrow(BookNotFoundException::new);
        User user = userRepository.findById(reviewInDTO.getUserId()).orElseThrow(UserNotFoundException::new);

        Review review = new Review();
        review.setTitle(reviewInDTO.getTitle());
        review.setComment(reviewInDTO.getComment());
        review.setReadingDays(reviewInDTO.getReadingDays());
        review.setRate(reviewInDTO.getRate());
        review.setContainSpoilers(reviewInDTO.getContainSpoilers() != null ? reviewInDTO.getContainSpoilers() : true);
        review.setDate(LocalDate.now());
        review.setBook(book);
        review.setUser(user);

        Review newReview = reviewRepository.save(review);

        recalculateBookRate(book);

        return toReviewOutDTO(newReview);
    }

    @Transactional
    public void deleteReview(Long reviewId) throws ReviewNotFoundException {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(ReviewNotFoundException::new);
        Book book = review.getBook();

        reviewRepository.delete(review);

        if (book != null) {
            recalculateBookRate(book);
        }
    }

    @Transactional
    public ReviewOutDTO updateReview(Long reviewId, ReviewInDTO reviewInDTO)
            throws ReviewNotFoundException, UserNotFoundException {

        Review review = reviewRepository.findById(reviewId).orElseThrow(ReviewNotFoundException::new);
        User user = userRepository.findById(reviewInDTO.getUserId()).orElseThrow(UserNotFoundException::new);

        review.setTitle(reviewInDTO.getTitle());
        review.setComment(reviewInDTO.getComment());
        review.setReadingDays(reviewInDTO.getReadingDays());
        review.setRate(reviewInDTO.getRate());
        if (reviewInDTO.getContainSpoilers() != null) {
            review.setContainSpoilers(reviewInDTO.getContainSpoilers());
        }
        review.setUser(user);

        Review updatedReview = reviewRepository.save(review);

        if (review.getBook() != null) {
            recalculateBookRate(review.getBook());
        }

        return toReviewOutDTO(updatedReview);
    }

    private void recalculateBookRate(Book book) {
        List<Review> reviews = reviewRepository.findByBookId(book.getId());
        if (reviews.isEmpty()) {
            book.setRate(0f);
        } else {
            float sum = 0f;
            for (Review r : reviews) {
                sum += r.getRate() != null ? r.getRate() : 0f;
            }
            book.setRate(sum / reviews.size());
        }
        bookRepository.save(book);
    }

    private List<ReviewOutDTO> toReviewOutDTOList(List<Review> reviews) {
        List<ReviewOutDTO> result = new ArrayList<>();
        for (Review review : reviews) {
            ReviewOutDTO dto = new ReviewOutDTO();
            dto.setId(review.getId());
            dto.setTitle(review.getTitle());
            dto.setComment(review.getComment());
            dto.setDate(review.getDate());
            dto.setReadingDays(review.getReadingDays());
            dto.setRate(review.getRate());
            dto.setContainSpoilers(review.getContainSpoilers());
            dto.setBookId(review.getBook() != null ? review.getBook().getId() : null);
            dto.setUserId(review.getUser() != null ? review.getUser().getId() : null);
            result.add(dto);
        }
        return result;
    }

    private ReviewOutDTO toReviewOutDTO(Review review) {
        ReviewOutDTO reviewOutDTO = new ReviewOutDTO();
        reviewOutDTO.setId(review.getId());
        reviewOutDTO.setTitle(review.getTitle());
        reviewOutDTO.setComment(review.getComment());
        reviewOutDTO.setDate(review.getDate());
        reviewOutDTO.setReadingDays(review.getReadingDays());
        reviewOutDTO.setRate(review.getRate());
        reviewOutDTO.setContainSpoilers(review.getContainSpoilers());
        reviewOutDTO.setBookId(review.getBook() != null ? review.getBook().getId() : null);
        reviewOutDTO.setUserId(review.getUser() != null ? review.getUser().getId() : null);
        return reviewOutDTO;
    }
}
