package com.example.Spring_Boot_vacances.controller;

import com.example.Spring_Boot_vacances.model.Booking;
import com.example.Spring_Boot_vacances.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        String result = bookingService.addBooking(booking);
        if (result.contains("Error")) {
            HttpStatus status = result.contains("already booked") ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;
            return new ResponseEntity<>(result, status);
        }
        return new ResponseEntity<>(bookingService.getAllBookings(), HttpStatus.OK);
    }
}