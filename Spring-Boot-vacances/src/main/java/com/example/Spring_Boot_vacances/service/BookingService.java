package com.example.Spring_Boot_vacances.service;

import com.example.Spring_Boot_vacances.model.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public String addBooking(Booking booking) {
        if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9) {
            return "Error: room number must be between 1 and 9";
        }

        for (Booking b : bookings) {
            if (b.getRoomNumber() == booking.getRoomNumber() &&
                    b.getBookingDate().equals(booking.getBookingDate())) {
                return "Error: room already booked on this date";
            }
        }

        bookings.add(booking);
        return "Booking added successfully";
    }
}