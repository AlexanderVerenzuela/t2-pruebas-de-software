package com.hotel.reserva.service;

import com.hotel.reserva.model.Reserva;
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
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

    @Test
    @DisplayName("Test 2: Debe mostrar error cuando el numero de habitacion no inicia con 1, 2 o 3 o no tiene 3 digitos")
    void test2_numeroHabitacionInvalido_debeMostrarMensajeHabitacionValida() {
        String resultado = reservaService.registrarHabitacion("405", "Carlos Perez", LocalDate.now().plusDays(2));

        assertEquals("Ingrese una habitación valida", resultado);
        verify(reservaRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("Test 3: Debe mostrar error cuando el nombre del cliente tiene menos de 4 caracteres alfabeticos")
    void test3_nombreClienteCorto_debeMostrarMensajeNombreInvalido() {
        String resultado = reservaService.registrarHabitacion("102", "Ana", LocalDate.now().plusDays(2));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verify(reservaRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("Test 4: Debe mostrar error cuando la fecha de reserva no es mayor a la fecha actual")
    void test4_fechaReservaNoMayorActual_debeMostrarMensajeFechaValida() {
        String resultado = reservaService.registrarHabitacion("204", "Carlos Perez", LocalDate.now());

        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(reservaRepository, never()).guardar(any());
    }

    @Test
    @DisplayName("Test 5: Debe registrar la habitacion exitosamente cuando todos los datos son validos")
    void test5_datosValidos_debeRegistrarExitosamente() {
        when(reservaRepository.guardar(any(Reserva.class))).thenReturn(true);

        String resultado = reservaService.registrarHabitacion("305", "Alexander Verenzuela", LocalDate.now().plusDays(5));

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository, times(1)).guardar(any(Reserva.class));
    }
}
