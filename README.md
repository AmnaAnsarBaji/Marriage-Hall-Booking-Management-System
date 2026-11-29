
# Marriage Hall Booking Management System

A web-based application developed using Spring Boot and MySQL to manage marriage hall bookings efficiently.

## Features

- Add new hall bookings
- View all bookings
- Update existing bookings
- Delete bookings
- Search booking details by ID
- Filter bookings by event date range
- Filter bookings by minimum hall capacity
- Filter bookings by booking status
- Prevent duplicate bookings for the same hall and date
- Validate booking details
- Responsive user interface

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- MySQL
- HTML
- CSS
- JavaScript
- Bootstrap 5
- Maven

## Booking Details

The system manages the following information:

- Booking ID
- Customer Name
- Hall Name
- Event Date
- Hall Capacity
- Rent Amount
- Booking Status

## Validation Rules

- Event date must be in the future.
- Hall capacity must be greater than 50.
- Rent amount must be greater than 0.
- Booking status is required.
- The same hall cannot be booked for the same date.

## Database Setup

1. Install MySQL.
2. Create a database named `marriage_hall_db`.
3. Configure your MySQL username and password in `application.properties`.

## How to Run

1. Clone this repository.
2. Open the project in Eclipse IDE.
3. Configure MySQL database credentials in `application.properties`.
4. Run the Spring Boot application.
5. Open your browser and visit:

   http://localhost:8080

## Author

Amna Ansar Baji

## 📸 Screenshots

### Home Page
![Home Page](screenshots/01_Home_Page.png)

### Booking Management
![Booking Management](screenshots/02_Booking_Management.png)

### Booking Records
![Booking Records](screenshots/03_Booking_Records.png)

### Booking Reports
![Booking Reports](screenshots/04_Booking_Reports.png)

### Booking Reports Results
![Booking Reports Results](screenshots/05_Booking_Reports_Results.png)
