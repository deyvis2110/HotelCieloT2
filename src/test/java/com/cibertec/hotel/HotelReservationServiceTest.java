package com.cibertec.hotel;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @Test
    void shouldShowErrorWhenRoomNumberIsInvalid() {
        ReservationRequest request =
                new ReservationRequest("499", "Carlos", LocalDate.now().plusDays(1));

        HotelReservationService hotelReservationService =
                new HotelReservationService(null);

        String result = hotelReservationService.register(request);
        assertEquals("Ingrese una habitación valida", result);
    }
}
