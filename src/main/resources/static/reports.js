
const API_URL = "/api/v1/hall-bookings";

const reportTableBody = document.getElementById("reportTableBody");

// Load all bookings when the reports page opens
document.addEventListener("DOMContentLoaded", function () {
    loadAllReports();
});

// Fetch and display reports
async function fetchReports(url) {

    if (!reportTableBody) return;

    try {
        const response = await fetch(url);

        if (!response.ok) {
            throw new Error("Failed to fetch reports. Status: " + response.status);
        }

        const bookings = await response.json();

        reportTableBody.innerHTML = "";

        if (bookings.length === 0) {
            reportTableBody.innerHTML = `
                <tr>
                    <td colspan="7" class="text-center">
                        No bookings found.
                    </td>
                </tr>
            `;
            return;
        }

        bookings.forEach(booking => {
            displayReport(booking);
        });

    } catch (error) {

        console.error("Error loading reports:", error);

        reportTableBody.innerHTML = `
            <tr>
                <td colspan="7" class="text-center text-danger">
                    Unable to load report data. Please check the server.
                </td>
            </tr>
        `;
    }
}

// Display booking in report table
function displayReport(booking) {

    let statusClass = "";

    if (booking.bookingStatus === "CONFIRMED") {
        statusClass = "bg-success";
    } else if (booking.bookingStatus === "PENDING") {
        statusClass = "bg-warning text-dark";
    } else if (booking.bookingStatus === "CANCELLED") {
        statusClass = "bg-danger";
    }

    const row = document.createElement("tr");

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
    `;

    reportTableBody.appendChild(row);
}

// Show all bookings
function loadAllReports() {
    fetchReports(API_URL);
}

// Filter bookings by date range
function filterByDate() {

    const start = document.getElementById("reportStartDate").value;
    const end = document.getElementById("reportEndDate").value;

    if (!start || !end) {
        alert("Please select both start date and end date.");
        return;
    }

    if (start > end) {
        alert("Start date cannot be after end date.");
        return;
    }

    const url = `${API_URL}/reports/dates?start=${encodeURIComponent(start)}&end=${encodeURIComponent(end)}`;

    fetchReports(url);
}

// Filter bookings by capacity
function filterByCapacity() {

    const minCapacity = document.getElementById("minCapacity").value;

    if (!minCapacity) {
        alert("Please enter minimum hall capacity.");
        return;
    }

    if (Number(minCapacity) <= 50) {
        alert("Hall capacity must be greater than 50.");
        return;
    }

    const url = `${API_URL}/reports/capacity?minCapacity=${encodeURIComponent(minCapacity)}`;

    fetchReports(url);
}

// Filter bookings by status
function filterByStatus() {

    const status = document.getElementById("reportStatus").value;

    if (!status) {
        alert("Please select a booking status.");
        return;
    }

    const url = `${API_URL}/reports/status?status=${encodeURIComponent(status)}`;

    fetchReports(url);
}
