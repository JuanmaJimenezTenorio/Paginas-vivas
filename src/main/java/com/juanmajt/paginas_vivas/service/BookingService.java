package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.domain.Booking;
import com.juanmajt.paginas_vivas.domain.BookingLine;
import com.juanmajt.paginas_vivas.domain.Bookshop;
import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.dto.BookingInDTO;
import com.juanmajt.paginas_vivas.dto.BookingLineInDTO;
import com.juanmajt.paginas_vivas.dto.BookingLineOutDTO;
import com.juanmajt.paginas_vivas.dto.BookingOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.BookshopNotFoundException;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.repository.BookRepository;
import com.juanmajt.paginas_vivas.repository.BookingRepository;
import com.juanmajt.paginas_vivas.repository.BookshopRepository;
import com.juanmajt.paginas_vivas.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookshopRepository bookshopRepository;
    @Autowired
    private BookRepository bookRepository;

    public BookingOutDTO addBooking(BookingInDTO bookingInDTO)
            throws UserNotFoundException, BookshopNotFoundException, BookNotFoundException {

        User user = userRepository.findById(bookingInDTO.getUserId())
                .orElseThrow(UserNotFoundException::new);
        Bookshop bookshop = bookshopRepository.findById(bookingInDTO.getBookshopId())
                .orElseThrow(BookshopNotFoundException::new);

        Booking booking = new Booking();
        booking.setCode("BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        booking.setRegisteredDate(LocalDate.now());
        booking.setPickup(false);
        booking.setNotes(bookingInDTO.getNotes());
        booking.setUser(user);
        booking.setBookshop(bookshop);

        int totalQuantity = 0;
        float totalAmount = 0f;
        List<BookingLine> lines = new ArrayList<>();

        for (BookingLineInDTO item : bookingInDTO.getItems()) {
            Book book = bookRepository.findById(item.getBookId())
                    .orElseThrow(BookNotFoundException::new);

            int qty = item.getQuantity();
            float price = (book.getPrice() != null) ? book.getPrice() : 0f;

            totalQuantity += qty;
            totalAmount += price * qty;

            BookingLine line = new BookingLine();
            line.setBooking(booking);
            line.setBook(book);
            line.setQuantity(qty);
            lines.add(line);
        }

        booking.setQuantity(totalQuantity);
        booking.setTotalAmount(totalAmount);
        booking.setLines(lines);

        Booking saved = bookingRepository.save(booking);

        List<BookingLineOutDTO> lineOutDTOs = new ArrayList<>();
        for (BookingLine line : saved.getLines()) {
            BookingLineOutDTO lineDTO = new BookingLineOutDTO();
            lineDTO.setId(line.getId());
            lineDTO.setBookId(line.getBook().getId());
            lineDTO.setQuantity(line.getQuantity());
            lineOutDTOs.add(lineDTO);
        }

        BookingOutDTO outDTO = new BookingOutDTO();
        outDTO.setId(saved.getId());
        outDTO.setCode(saved.getCode());
        outDTO.setQuantity(saved.getQuantity());
        outDTO.setTotalAmount(saved.getTotalAmount());
        outDTO.setPickup(saved.getPickup());
        outDTO.setRegisteredDate(saved.getRegisteredDate());
        outDTO.setNotes(saved.getNotes());
        outDTO.setUserId(user.getId());
        outDTO.setBookshopId(bookshop.getId());
        outDTO.setLines(lineOutDTOs);

        return outDTO;
    }
}
