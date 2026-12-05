package com.cibertec.hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;

class HotelReservationServiceTest {

    @Test
    void shouldShowErrorWhenAnyFieldIsBlank() {
        ReservationRequest request =
                new ReservationRequest("", "Carlos", LocalDate.now().plusDays(1));
        HotelReservationService hotelReservationService =
                new HotelReservationService(null);
        String result = hotelReservationService.register(request);
        assertEquals("Debe ingresar los datos requeridos", result);
    }
}
