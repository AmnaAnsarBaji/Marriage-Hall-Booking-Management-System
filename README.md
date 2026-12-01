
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
3. Configure your MySQL username in `application.properties`.
4. Set your database password using the `DB_PASSWORD` environment variable.

## How to Run

1. Clone this repository.
2. Open the project in Eclipse IDE.
3. Configure the MySQL database.
4. Set the `DB_PASSWORD` environment variable.
5. Run the Spring Boot application.
6. Open your browser and visit:

   `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/hall-bookings` | Get all bookings |
| GET | `/api/v1/hall-bookings/{id}` | Get booking by ID |
| POST | `/api/v1/hall-bookings` | Create a new booking |
| PUT | `/api/v1/hall-bookings/{id}` | Update a booking |
| DELETE | `/api/v1/hall-bookings/{id}` | Delete a booking |
| GET | `/api/v1/hall-bookings/reports/dates?start=YYYY-MM-DD&end=YYYY-MM-DD` | Filter bookings by date range |
| GET | `/api/v1/hall-bookings/reports/capacity?minCapacity=VALUE` | Filter bookings by minimum capacity |
| GET | `/api/v1/hall-bookings/reports/status?status=STATUS` | Filter bookings by status |

## Screenshots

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

## Live Demo

[Marriage Hall Booking Management System](https://marriage-hall-booking-management-system-production.up.railway.app)

## Author

**Amna Ansar Baji**
