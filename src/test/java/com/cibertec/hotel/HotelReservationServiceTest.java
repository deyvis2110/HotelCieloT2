package com.cibertec.hotel;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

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

    @Test
    void shouldShowErrorWhenClientNameHasLessThanFourLetters() {
        ReservationRequest request =
                new ReservationRequest("101", "Ana", LocalDate.now().plusDays(1));

        HotelReservationService hotelReservationService =
                new HotelReservationService(null);

        String result = hotelReservationService.register(request);

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                result
        );
    }


    @Test
    void shouldShowErrorWhenReservationDateIsTodayOrEarlier() {
        ReservationRequest request =
                new ReservationRequest("101", "Carlos", LocalDate.now());

        HotelReservationService hotelReservationService =
                new HotelReservationService(null);
        String result = hotelReservationService.register(request);

        assertEquals("Debe ingresar una fecha valida", result);
    }

    @Test
    void shouldRegisterSuccessfullyWhenAllDataIsValid() {
        ReservationRepository reservationRepository =
                mock(ReservationRepository.class);

        HotelReservationService hotelReservationService =
                new HotelReservationService(reservationRepository);

        ReservationRequest request =
                new ReservationRequest("101", "Carlos", LocalDate.now().plusDays(1));

        String result = hotelReservationService.register(request);

        assertEquals("El registro ha sido exitoso", result);
        verify(reservationRepository).save(request);
    }
}
