package com.paiweb.tasks;

import com.paiweb.utils.DataWriter;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.util.HashMap;
import java.util.Map;

public class GuardarDatosPaciente implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        Map<String, String> datos = new HashMap<>();

        datos.put("escenario", "paciente registrado");
        datos.put("numeroDocumento", actor.recall("numeroDocumento"));
        datos.put("tipoDocumento", actor.recall("tipoDocumento"));
        datos.put("nombre", actor.recall("nombre"));
        datos.put("fechaNacimiento", actor.recall("fechaNacimiento"));
        datos.put("telefono", actor.recall("numeroCelular"));
        datos.put("direccion", actor.recall("direccion"));

        DataWriter.escribir(datos);
    }

    public static GuardarDatosPaciente enCSV() {
        return new GuardarDatosPaciente();
    }
}