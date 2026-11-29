package com.example.demo.repository;

import com.example.demo.entity.HallBooking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HallBookingRepository extends JpaRepository<HallBooking, Long> {

    // Report bookings between two dates
    List<HallBooking> findByEventDateBetween(
            LocalDate start, LocalDate end);

    // Find halls with minimum capacity
    List<HallBooking> findByHallCapacityGreaterThanEqual(
            int minCapacity);

    // Find bookings by status
    List<HallBooking> findByBookingStatusIgnoreCase(
            String status);

    // Check whether a hall is already booked on a date
    boolean existsByHallNameIgnoreCaseAndEventDate(
            String hallName, LocalDate eventDate);

    // Check duplicate booking while excluding the current booking ID
    boolean existsByHallNameIgnoreCaseAndEventDateAndBookingIDNot(
            String hallName, LocalDate eventDate, Long bookingID);
}