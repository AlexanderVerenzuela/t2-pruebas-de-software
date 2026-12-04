package com.hotel.reserva.service;

import com.hotel.reserva.model.Reserva;
import com.hotel.reserva.repository.ReservaRepository;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class ReservaService {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";
    public static final String MSG_NOMBRE_INVALIDO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    public static final String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";
    public static final String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";

    private static final int MIN_LETRAS_NOMBRE = 4;
    private static final Pattern PATRON_HABITACION = Pattern.compile("^[1-3][0-9]{2}$");

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        String errorValidacion = validarDatos(numeroHabitacion, nombreCliente, fechaReserva);
        if (errorValidacion != null) {
            return errorValidacion;
        }

        Reserva nuevaReserva = new Reserva(numeroHabitacion.trim(), nombreCliente.trim(), fechaReserva);
        reservaRepository.guardar(nuevaReserva);
        return MSG_REGISTRO_EXITOSO;
    }

    private String validarDatos(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (esCampoVacio(numeroHabitacion) || esCampoVacio(nombreCliente) || fechaReserva == null) {
            return MSG_DATOS_REQUERIDOS;
        }
        if (!esHabitacionValida(numeroHabitacion)) {
            return MSG_HABITACION_INVALIDA;
        }
        if (!esNombreValido(nombreCliente)) {
            return MSG_NOMBRE_INVALIDO;
        }
        if (!esFechaValida(fechaReserva)) {
            return MSG_FECHA_INVALIDA;
        }
        return null;
    }

    private boolean esCampoVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return PATRON_HABITACION.matcher(numeroHabitacion.trim()).matches();
    }

    private boolean esNombreValido(String nombreCliente) {
        long cantidadLetras = nombreCliente.chars()
                .filter(Character::isLetter)
                .count();
        return cantidadLetras >= MIN_LETRAS_NOMBRE;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(LocalDate.now());
    }
}
