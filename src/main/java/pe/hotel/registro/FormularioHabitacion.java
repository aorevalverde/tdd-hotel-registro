package pe.hotel.registro;

import java.time.LocalDate;

public record FormularioHabitacion(String numero, String cliente, LocalDate fechaReserva) {
}