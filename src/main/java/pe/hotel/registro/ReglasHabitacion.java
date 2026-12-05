package pe.hotel.registro;

import java.time.LocalDate;

public class ReglasHabitacion {

    public String evaluar(FormularioHabitacion formulario, LocalDate hoy) {
        if (!formulario.numero().matches("[123]\\d{2}")) {
            return Avisos.HABITACION;
        }
        return Avisos.EXITO;
    }
}