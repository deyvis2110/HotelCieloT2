package com.cibertec.hotel;

import java.time.LocalDate;

public class HotelReservationService {
    public HotelReservationService(Object ignored) {
    }
    public String register(ReservationRequest request) {
        if (request.roomNumber() == null || request.roomNumber().isBlank()
                || request.clientName() == null || request.clientName().isBlank()
                || request.reservationDate() == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!request.roomNumber().matches("[123]\\d{2}")) {
            return "Ingrese una habitación valida";
        }

        if (!hasAtLeastFourLetters(request.clientName())) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!request.reservationDate().isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "";
    }

    private boolean hasAtLeastFourLetters(String clientName) {
        long letterCount = clientName.chars()
                .filter(Character::isLetter)
                .count();

        return letterCount >= 4;
    }
}
