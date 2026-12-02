
package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "hall_bookings")
public class HallBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingID;

    // Customer Name Validation
    @NotBlank(message = "Customer name is required")
    @Size(min = 3, max = 50, message = "Customer name must contain 3 to 50 characters")
    @Pattern(regexp = "^[A-Za-z]+( [A-Za-z]+)*$",
             message = "Customer name must contain only letters")
    private String customerName;

    // Hall Name Validation
    @NotBlank(message = "Hall name is required")
    @Size(min = 3, max = 50, message = "Hall name must contain 3 to 50 characters")
    @Pattern(regexp = "^[A-Za-z]+( [A-Za-z]+)*$",
             message = "Hall name must contain only letters")
    private String hallName;

    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;

    @Min(value = 51, message = "Hall capacity must be greater than 50")
    private int hallCapacity;

    @Positive(message = "Rent amount must be greater than 0")
    private double rentAmount;

    @NotBlank(message = "Booking status is required")
    private String bookingStatus;

    public HallBooking() {
    }

    // Getters and Setters

    public Long getBookingID() {
        return bookingID;
    }

    public void setBookingID(Long bookingID) {
        this.bookingID = bookingID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getHallName() {
        return hallName;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public int getHallCapacity() {
        return hallCapacity;
    }

    public void setHallCapacity(int hallCapacity) {
        this.hallCapacity = hallCapacity;
    }

    public double getRentAmount() {
        return rentAmount;
    }

    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
