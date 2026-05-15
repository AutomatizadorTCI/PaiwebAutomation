package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import static com.paiweb.userInterfaces.CrearPacienteUI.*;

public class SeleccionarFechaHora implements Task {

    public static SeleccionarFechaHora enElDatePicker() {
        return Tasks.instrumented(SeleccionarFechaHora.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // 🔥 1. Calcular fecha (mayor de edad)
        LocalDate hoy = LocalDate.now();

        int year = hoy.getYear() - 19;
        int day = hoy.getDayOfMonth();
        String month = hoy.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        String yearStr = String.valueOf(year);
        String fechaCompleta = day + " " + month + " " + year;

        // Guardar para reutilizar (opcional)
        actor.remember("year", yearStr);
        actor.remember("fechaSeleccionada", fechaCompleta);

        actor.attemptsTo(
                // 🔥 2. Seleccionar año
                Click.on(DATA_PICK_YEAR),
                com.paiweb.tasks.ScrollToYear.hasta(yearStr),
                Click.on(DATA_PICK_YEAR_DINAMICO.of(yearStr)),

                // 🔥 3. Seleccionar día dinámico
                Click.on(
                        Target.the("Fecha dinámica")
                                .locatedBy("//android.view.View[@content-desc='0" + fechaCompleta + "']")
                ),

                // 🔥 4. Confirmar (si aplica en tu app)
                Click.on(BTN_CONFIRMAR_FECHA) // ajusta si tu botón es SET
        );
    }
}