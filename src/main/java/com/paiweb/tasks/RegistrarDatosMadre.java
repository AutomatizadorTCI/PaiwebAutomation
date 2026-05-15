package com.paiweb.tasks;

import com.github.javafaker.Faker;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.Locale;

import static com.paiweb.userInterfaces.RegistroMadreUI.*;

public class RegistrarDatosMadre implements Task {

    private final Faker faker = new Faker(new Locale("es"));

    public static RegistrarDatosMadre conDatosDinamicos() {
        return Tasks.instrumented(RegistrarDatosMadre.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String numeroDocumento = faker.number().digits(10);
        String primerNombre = faker.name().firstName();
        String segundoNombre = faker.name().firstName();
        String primerApellido = faker.name().lastName();
        String segundoApellido = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String telefono = "3" + faker.number().digits(9);

        String tipoDocumento = "Cédula de ciudadanía";
        String regimen = "Subsidiado";
        String aseguradora = "SURA";
        String etnia = "Ninguna";

        actor.remember("madreDocumento", numeroDocumento);
        actor.remember("madreNombre", primerNombre + " " + primerApellido);

        actor.attemptsTo(
                Click.on(INPUT_TIPO_DOCUMENTO),
                Enter.theValue(tipoDocumento).into(INPUT_TIPO_DOCUMENTO),
                Click.on(OPTION_AUTOCOMPLETE.of(tipoDocumento)),
                Enter.theValue(numeroDocumento).into(INPUT_NUMERO_DOCUMENTO),
                Enter.theValue(primerNombre).into(INPUT_PRIMER_NOMBRE),
                Enter.theValue(segundoNombre).into(INPUT_SEGUNDO_NOMBRE),
                Enter.theValue(primerApellido).into(INPUT_PRIMER_APELLIDO),
                Enter.theValue(segundoApellido).into(INPUT_SEGUNDO_APELLIDO),
                Enter.theValue(email).into(INPUT_EMAIL),
                Enter.theValue(telefono).into(INPUT_TELEFONO),
                Click.on(INPUT_REGIMEN),
                Enter.theValue(regimen).into(INPUT_REGIMEN),
                Click.on(OPTION_AUTOCOMPLETE.of(regimen)),
                Click.on(INPUT_ASEGURADORA),
                Enter.theValue(aseguradora).into(INPUT_ASEGURADORA),
                Click.on(OPTION_AUTOCOMPLETE.of(aseguradora)),
                Click.on(INPUT_ETNIA),
                Enter.theValue(etnia).into(INPUT_ETNIA),
                Click.on(OPTION_AUTOCOMPLETE.of(etnia)),
                Click.on(RADIO_DESPLAZADO_NO),
                Click.on(BTN_CONTINUAR)
        );
    }
}