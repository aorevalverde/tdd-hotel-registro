package pe.hotel.registro;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReglasHabitacionTest {

    private static final LocalDate HOY = LocalDate.of(2026, 12, 5);
    private final ReglasHabitacion reglas = new ReglasHabitacion();

    @Test
    void prueba1_datosValidos_registroExitoso() {
        FormularioHabitacion f = new FormularioHabitacion("205", "Maria", HOY.plusDays(10));
        assertEquals("El registro ha sido exitoso", reglas.evaluar(f, HOY));
    }

    @Test
    void prueba2_habitacionFueraDeRango_esInvalida() {
        FormularioHabitacion f = new FormularioHabitacion("450", "Maria", HOY.plusDays(10));
        assertEquals("Ingrese una habitación valida", reglas.evaluar(f, HOY));
    }


    @Test
    void prueba3_nombreConTresLetras_esInvalido() {
        FormularioHabitacion f = new FormularioHabitacion("205", "Lu1s", HOY.plusDays(10));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", reglas.evaluar(f, HOY));
    }

    @Test
    void prueba4_fechaIgualAHoy_esInvalida() {
        FormularioHabitacion f = new FormularioHabitacion("205", "Maria", HOY);
        assertEquals("Debe ingresar una fecha valida", reglas.evaluar(f, HOY));
    }

    @Test
    void prueba5_clienteEnBlanco_pideDatosRequeridos() {
        FormularioHabitacion f = new FormularioHabitacion("205", "", HOY.plusDays(10));
        assertEquals("Debe ingresar los datos requeridos", reglas.evaluar(f, HOY));
    }
}