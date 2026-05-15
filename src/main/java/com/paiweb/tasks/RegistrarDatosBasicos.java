package com.paiweb.tasks;

import com.paiweb.utils.DataGenerator;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.paiweb.userInterfaces.CrearPacienteUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarDatosBasicos implements Task {

    public static RegistrarDatosBasicos conDatosDinamicos() {
        return Tasks.instrumented(RegistrarDatosBasicos.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // 🔥 Generar datos dinámicos
        String nombre = DataGenerator.generarNombre();
        String apellido = DataGenerator.generarApellido();
        String fechaNacimiento = DataGenerator.generarFechaNacimiento();
        String tipoDocumento = DataGenerator.generarTipoDocumento();

        // 🔥 Guardarlos en el actor
        actor.remember("nombre", nombre);
        actor.remember("apellido", apellido);
        actor.remember("fechaNacimiento", fechaNacimiento);
        actor.remember("tipoDocumento", tipoDocumento);

        actor.attemptsTo(
                //WaitUntil.the(INPUT_LISTA.of("datos-basicos-numero-documento"), isVisible()).forNoMoreThan(30).seconds(),
                //Click.on(INPUT_LISTA.of("datos-basicos-numero-documento")),
                //Enter.theValue(numeroDocumento)
                       // .into(INPUT_LISTA.of("datos-basicos-numero-documento")),
                WaitUntil.the(INPUT_LISTA.of("datos-basicos-primer-nombre"), isVisible()).forNoMoreThan(30).seconds(),
                Enter.theValue(nombre)
                        .into(INPUT_LISTA.of("datos-basicos-primer-nombre")),

                Enter.theValue(apellido)
                        .into(INPUT_LISTA.of("datos-basicos-primer-apellido")),

                Click.on(INPUT_LISTA.of("datos-basicos-fecha-nacimiento")),
                CambiarANativo.desdeWebView(),
                SeleccionarFechaHora.enElDatePicker(),
                CambiarAWebView.desdeLaApk(),
                Click.on(INPUT_LISTA.of("datos-basicos-sexo")),
                Click.on(OPTION_LIST.of("Hombre")),

                Click.on(INPUT_LISTA.of("datos-basicos-pais-nacimiento")),
                Enter.theValue("COLOMBIA")
                        .into(INPUT_LISTA.of("datos-basicos-pais-nacimiento")),
                Click.on(OPTION_LIST.of("COLOMBIA")),
                Click.on(INPUT_LISTA.of("datos-basicos-departamento-nacimiento")),
                Enter.theValue("BOGOTÁ, D.C.")
                        .into(INPUT_LISTA.of("datos-basicos-departamento-nacimiento")),
                Click.on(OPTION_LIST.of("BOGOTÁ, D.C.")),
                Click.on(INPUT_LISTA.of("datos-basicos-municipio-nacimiento")),
                Enter.theValue("BOGOTÁ, D.C.")
                        .into(INPUT_LISTA.of("datos-basicos-municipio-nacimiento")),
                Click.on(OPTION_LIST.of("BOGOTÁ, D.C.")),
                Click.on(BTN_CONTINUAR.of("submit"))
        );
    }
}