
package com.example.demo.controller;

import com.example.demo.entity.HallBooking;
import com.example.demo.service.HallBookingService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.format.annotation.DateTimeFormat;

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

    // 1. GET - Get all bookings
    @GetMapping
    public ResponseEntity<List<HallBooking>> getAllBookings() {

        return ResponseEntity.ok(service.getAllBookings());
    }

    // 2. GET - Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<HallBooking> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getBookingById(id));
    }

    // 3. POST - Create a new booking
    @PostMapping
    public ResponseEntity<?> createBooking(
            @Valid @RequestBody HallBooking booking) {

        try {

            HallBooking savedBooking =
                    service.createBooking(booking);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedBooking);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // 4. PUT - Update an existing booking
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody HallBooking booking) {

        try {

            HallBooking updatedBooking =
                    service.updateBooking(id, booking);

            return ResponseEntity.ok(updatedBooking);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // 5. DELETE - Delete a booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(
            @PathVariable Long id) {

        service.deleteBooking(id);

        return ResponseEntity.noContent().build();
    }

    // 6. GET - Filter bookings by date range
    @GetMapping("/reports/dates")
    public ResponseEntity<List<HallBooking>> reportByDates(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        return ResponseEntity.ok(
                service.getBookingsByDateRange(start, end)
        );
    }

    // 7. GET - Filter bookings by minimum capacity
    @GetMapping("/reports/capacity")
    public ResponseEntity<List<HallBooking>> reportByCapacity(
            @RequestParam int minCapacity) {

        return ResponseEntity.ok(
                service.getBookingsByCapacity(minCapacity)
        );
    }

    // 8. GET - Filter bookings by status
    @GetMapping("/reports/status")
    public ResponseEntity<List<HallBooking>> reportByStatus(
            @RequestParam String status) {

        return ResponseEntity.ok(
                service.getBookingsByStatus(status)
        );
    }
}
