package com.hotel.reserva.service;

import com.hotel.reserva.repository.ReservaRepository;

import java.time.LocalDate;

public class ReservaService {

    public static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (esCampoVacio(numeroHabitacion) || esCampoVacio(nombreCliente) || fechaReserva == null) {
            return MSG_DATOS_REQUERIDOS;
        }
        return "";
    }

    private boolean esCampoVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
