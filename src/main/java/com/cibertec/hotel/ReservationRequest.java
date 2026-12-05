package com.cibertec.hotel;

import java.time.LocalDate;

public record ReservationRequest(
        String roomNumber,
        String clientName,
        LocalDate reservationDate) {
}
