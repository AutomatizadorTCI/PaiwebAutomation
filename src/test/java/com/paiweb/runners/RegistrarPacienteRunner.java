package com.paiweb.runners;



import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        glue = "com.paiweb.stepDefinitions",
        features = "src/test/resources/features/registrarPacientes.feature",
        tags = "@crearPacienteNuevo",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class RegistrarPacienteRunner {
}
