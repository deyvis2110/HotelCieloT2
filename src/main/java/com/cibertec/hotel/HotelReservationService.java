package com.cibertec.hotel;

public class HotelReservationService {
    public HotelReservationService(Object ignored) {
    }
    public String register(ReservationRequest request) {
        if (request.roomNumber() == null || request.roomNumber().isBlank()
                || request.clientName() == null || request.clientName().isBlank()
                || request.reservationDate() == null) {
            return "Debe ingresar los datos requeridos";
        }
        return "";

    }
}
