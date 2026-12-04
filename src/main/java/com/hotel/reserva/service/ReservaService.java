package com.hotel.reserva.service;

import com.hotel.reserva.repository.ReservaRepository;

import java.time.LocalDate;

public class ReservaService {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (esCampoVacio(numeroHabitacion) || esCampoVacio(nombreCliente) || fechaReserva == null) {
            return MSG_DATOS_REQUERIDOS;
        }
        if (!numeroHabitacion.matches("^[1-3][0-9]{2}$")) {
            return MSG_HABITACION_INVALIDA;
        }
        return "";
    }

    private boolean esCampoVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
