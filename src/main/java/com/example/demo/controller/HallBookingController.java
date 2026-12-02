package com.example.demo.controller;

import com.example.demo.entity.HallBooking;
import com.example.demo.service.HallBookingService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/hall-bookings")
@CrossOrigin
public class HallBookingController {

    private final HallBookingService service;

    public HallBookingController(HallBookingService service) {
        this.service = service;
    }

    // Get all bookings
    @GetMapping
    public List<HallBooking> getAllBookings() {
        return service.getAllBookings();
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public HallBooking getBookingById(@PathVariable Long id) {
        return service.getBookingById(id);
    }

    // Add new booking
    @PostMapping
    public ResponseEntity<?> createBooking(
            @Valid @RequestBody HallBooking booking) {

        try {
            HallBooking savedBooking = service.createBooking(booking);

            // 201 Created for successful booking creation
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedBooking);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // Update booking
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody HallBooking booking) {

        try {
            HallBooking updatedBooking = service.updateBooking(id, booking);
            return ResponseEntity.ok(updatedBooking);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // Delete booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        service.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    // Report by date range
    @GetMapping("/reports/dates")
    public List<HallBooking> reportByDates(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return service.getBookingsByDateRange(start, end);
    }

    // Report by minimum capacity
    @GetMapping("/reports/capacity")
    public List<HallBooking> reportByCapacity(
            @RequestParam int minCapacity) {

        return service.getBookingsByCapacity(minCapacity);
    }

    // Report by booking status
    @GetMapping("/reports/status")
    public List<HallBooking> reportByStatus(
            @RequestParam String status) {

        return service.getBookingsByStatus(status);
    }
}

