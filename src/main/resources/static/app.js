const API_URL = "http://localhost:8080/api/v1/hall-bookings";

const bookingForm = document.getElementById("bookingForm");
const bookingTableBody = document.getElementById("bookingTableBody");

let editingBookingId = null;


// =====================================
// LOAD BOOKINGS
// =====================================

document.addEventListener("DOMContentLoaded", function () {
    if (bookingForm && bookingTableBody) {
        loadBookings();
    }
});


// =====================================
// FETCH AND DISPLAY BOOKINGS
// =====================================

async function loadBookings() {
    if (!bookingTableBody) return;

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to load bookings");
        }

        const bookings = await response.json();

        bookingTableBody.innerHTML = "";

        if (bookings.length === 0) {
            bookingTableBody.innerHTML = `
                <tr>
                    <td colspan="8" class="text-center">
                        No bookings found.
                    </td>
                </tr>
            `;
            return;
        }

        bookings.forEach(displayBooking);

    } catch (error) {
        console.error("Error loading bookings:", error);

        bookingTableBody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center text-danger">
                    Unable to load bookings. Please check the server.
                </td>
            </tr>
        `;
    }
}


// =====================================
// DISPLAY BOOKING
// =====================================

function displayBooking(booking) {

    const row = document.createElement("tr");

    let statusClass = "";

    if (booking.bookingStatus === "CONFIRMED") {
        statusClass = "bg-success";
    } else if (booking.bookingStatus === "PENDING") {
        statusClass = "bg-warning text-dark";
    } else if (booking.bookingStatus === "CANCELLED") {
        statusClass = "bg-danger";
    }

    row.innerHTML = `
        <td>${booking.bookingID}</td>
        <td>${booking.customerName}</td>
        <td>${booking.hallName}</td>
        <td>${booking.eventDate}</td>
        <td>${booking.hallCapacity}</td>
        <td>₹${booking.rentAmount}</td>
        <td>
            <span class="badge ${statusClass}">
                ${booking.bookingStatus}
            </span>
        </td>
        <td>
            <button class="btn btn-warning btn-sm me-1"
                    onclick="editBooking(${booking.bookingID})">
                Edit
            </button>

            <button class="btn btn-danger btn-sm"
                    onclick="deleteBooking(${booking.bookingID})">
                Delete
            </button>
        </td>
    `;

    bookingTableBody.appendChild(row);
}


// =====================================
// GET ERROR MESSAGE
// =====================================

async function getErrorMessage(response) {

    try {
        const data = await response.json();

        return data.message || "Something went wrong.";

    } catch (error) {
        return "Request failed. Please try again.";
    }
}


// =====================================
// ADD OR UPDATE BOOKING
// =====================================

if (bookingForm) {

    bookingForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        const booking = {
            customerName: document.getElementById("customerName").value.trim(),
            hallName: document.getElementById("hallName").value.trim(),
            eventDate: document.getElementById("eventDate").value,
            hallCapacity: parseInt(document.getElementById("hallCapacity").value),
            rentAmount: parseFloat(document.getElementById("rentAmount").value),
            bookingStatus: document.getElementById("bookingStatus").value
        };

        try {

            let response;

            if (editingBookingId !== null) {

                response = await fetch(`${API_URL}/${editingBookingId}`, {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(booking)
                });

            } else {

                response = await fetch(API_URL, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(booking)
                });
            }

            if (response.ok) {

                if (editingBookingId !== null) {
                    alert("Booking updated successfully!");
                } else {
                    alert("Booking added successfully!");
                }

                bookingForm.reset();

                editingBookingId = null;

                const submitButton =
                    bookingForm.querySelector('button[type="submit"]');

                if (submitButton) {
                    submitButton.textContent = "Add Booking";
                }

                loadBookings();

            } else {

                const errorMessage = await getErrorMessage(response);

                alert("⚠️ " + errorMessage);
            }

        } catch (error) {

            console.error("Error saving booking:", error);

            alert("Unable to connect to the server.");
        }
    });


    // =====================================
    // CLEAR FORM
    // =====================================

    bookingForm.addEventListener("reset", function () {

        editingBookingId = null;

        const submitButton =
            bookingForm.querySelector('button[type="submit"]');

        if (submitButton) {
            submitButton.textContent = "Add Booking";
        }
    });
}


// =====================================
// EDIT BOOKING
// =====================================

async function editBooking(id) {

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            alert("Unable to fetch booking details.");
            return;
        }

        const booking = await response.json();

        document.getElementById("customerName").value =
            booking.customerName;

        document.getElementById("hallName").value =
            booking.hallName;

        document.getElementById("eventDate").value =
            booking.eventDate;

        document.getElementById("hallCapacity").value =
            booking.hallCapacity;

        document.getElementById("rentAmount").value =
            booking.rentAmount;

        document.getElementById("bookingStatus").value =
            booking.bookingStatus;

        editingBookingId = id;

        const submitButton =
            bookingForm.querySelector('button[type="submit"]');

        if (submitButton) {
            submitButton.textContent = "Update Booking";
        }

        bookingForm.scrollIntoView({
            behavior: "smooth",
            block: "center"
        });

    } catch (error) {

        console.error("Error editing booking:", error);

        alert("Unable to load booking details.");
    }
}


// =====================================
// DELETE BOOKING
// =====================================

async function deleteBooking(id) {

    if (!confirm("Are you sure you want to delete this booking?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (response.ok) {

            alert("Booking deleted successfully!");

            loadBookings();

        } else {

            alert("Failed to delete booking.");
        }

    } catch (error) {

        console.error("Error deleting booking:", error);

        alert("Error connecting to server.");
    }
}