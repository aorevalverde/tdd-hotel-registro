package pe.hotel.registro;

import java.time.LocalDate;

public class ReglasHabitacion {

    public String evaluar(FormularioHabitacion formulario, LocalDate hoy) {
        if (!numeroValido(formulario.numero())) {
            return Avisos.HABITACION;
        }
        return Avisos.EXITO;
    }

    private boolean numeroValido(String numero) {
        return numero.matches("[123]\\d{2}");
    }
}