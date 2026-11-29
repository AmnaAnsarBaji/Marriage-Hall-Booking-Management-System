package com.example.demo.service;

import com.example.demo.entity.HallBooking;
import com.example.demo.repository.HallBookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@Service
public class HallBookingService {

    private final HallBookingRepository repository;

    public HallBookingService(HallBookingRepository repository) {
        this.repository = repository;
    }

    // Get all bookings
    public List<HallBooking> getAllBookings() {
        return repository.findAll();
    }

    // Get booking by ID
    public HallBooking getBookingById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found with ID: " + id));
    }

    // Create booking
    public HallBooking createBooking(HallBooking booking) {
        validateBooking(booking);

        // Prevent duplicate booking for same hall and date
        if (repository.existsByHallNameIgnoreCaseAndEventDate(
                booking.getHallName(), booking.getEventDate())) {

            throw new RuntimeException(
                    "This hall is already booked on this date. Please book on another day.");
        }

        return repository.save(booking);
    }

    // Update booking
    public HallBooking updateBooking(Long id, HallBooking updatedBooking) {

        HallBooking existing = getBookingById(id);

        validateBooking(updatedBooking);

        // Check duplicate booking while excluding the current booking
        if (repository.existsByHallNameIgnoreCaseAndEventDateAndBookingIDNot(
                updatedBooking.getHallName(),
                updatedBooking.getEventDate(),
                id)) {

            throw new RuntimeException(
                    "This hall is already booked on this date. Please book on another day.");
        }

        existing.setCustomerName(updatedBooking.getCustomerName());
        existing.setHallName(updatedBooking.getHallName());
        existing.setEventDate(updatedBooking.getEventDate());
        existing.setHallCapacity(updatedBooking.getHallCapacity());
        existing.setRentAmount(updatedBooking.getRentAmount());
        existing.setBookingStatus(updatedBooking.getBookingStatus());

        return repository.save(existing);
    }

    // Delete booking
    public void deleteBooking(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Booking not found with ID: " + id);
        }

        repository.deleteById(id);
    }

    // Report by date range
    public List<HallBooking> getBookingsByDateRange(
            LocalDate start, LocalDate end) {
        return repository.findByEventDateBetween(start, end);
    }

    // Report by capacity
    public List<HallBooking> getBookingsByCapacity(int minCapacity) {
        return repository.findByHallCapacityGreaterThanEqual(minCapacity);
    }

    // Report by status
    public List<HallBooking> getBookingsByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status);
    }

    // Validation
    private void validateBooking(HallBooking booking) {

        if (booking.getEventDate() == null ||
                !booking.getEventDate().isAfter(LocalDate.now())) {

            throw new RuntimeException(
                    "Event date must be in the future");
        }

        if (booking.getHallCapacity() <= 50) {
            throw new RuntimeException(
                    "Hall capacity must be greater than 50");
        }

        if (booking.getRentAmount() <= 0) {
            throw new RuntimeException(
                    "Rent amount must be greater than 0");
        }

        if (booking.getBookingStatus() == null ||
                booking.getBookingStatus().isBlank()) {

            throw new RuntimeException(
                    "Booking status is required");
        }
    }
}