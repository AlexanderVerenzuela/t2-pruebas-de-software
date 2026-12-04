package com.hotel.reserva.service;

import com.hotel.reserva.repository.ReservaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    @DisplayName("Test 1: Debe mostrar error cuando se ingresa un valor en blanco en cualquier campo")
    void test1_camposEnBlanco_debeMostrarMensajeDatosRequeridos() {
        String resultado = reservaService.registrarHabitacion("   ", "Carlos Perez", LocalDate.now().plusDays(2));

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verify(reservaRepository, never()).guardar(any());
    }
}
