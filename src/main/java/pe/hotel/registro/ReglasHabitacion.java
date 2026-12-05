package pe.hotel.registro;

import java.time.LocalDate;

public class ReglasHabitacion {

    public String evaluar(FormularioHabitacion formulario, LocalDate hoy) {
        if (hayCamposVacios(formulario)) {
            return Avisos.VACIO;
        }
        if (!numeroValido(formulario.numero())) {
            return Avisos.HABITACION;
        }
        if (!nombreValido(formulario.cliente())) {
            return Avisos.NOMBRE;
        }
        if (!fechaValida(formulario.fechaReserva(), hoy)) {
            return Avisos.FECHA;
        }
        return Avisos.EXITO;
    }

    private boolean hayCamposVacios(FormularioHabitacion formulario) {
        return formulario.numero().isBlank() || formulario.cliente().isBlank();
    }

    private boolean numeroValido(String numero) {
        return numero.matches("[123]\\d{2}");
    }

    private boolean nombreValido(String cliente) {
        return cliente.chars().filter(Character::isLetter).count() >= 4;
    }

    private boolean fechaValida(LocalDate fechaReserva, LocalDate hoy) {
        return fechaReserva.isAfter(hoy);
    }
}