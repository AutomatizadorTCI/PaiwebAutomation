package com.paiweb.stepDefinitions;

import com.paiweb.questions.ValidarRegistroPaciente;
import com.paiweb.tasks.*;
import com.paiweb.utils.DataGenerator;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.thucydides.core.webdriver.WebDriverFacade;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistrarPacienteNuevo {

    @Before
    public void actorConfig() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el {actor} ha iniciado sesion exitosamente y se encuentra en el módulo de consulta de pacientes")
    public void el_usuario_ha_iniciado_sesion_exitosamente_y_se_encuentra_en_el_módulo_de_consulta_de_pacientes(Actor actor) {
        theActorInTheSpotlight().attemptsTo(
                CambiarAWebView.desdeLaApk(),
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador(),
                ValidarLogin.exitoso(),
                ValidarMensajeDatosNoSincronizados.enLaPantalla(),
                //DescargarDatosMaestro.enElDispositivo(),
                // ValidarDatosMaestroDescargados.enELDispositivo()
                NavegarAModuloConsulta.dePaciente()
        );
    }

    @When("el usuario realiza una búsqueda con datos inexistentes")
    public void realiza_una_búsqueda_con_datos_inexistentes() {

        String numeroDocumento = DataGenerator.generarNumeroDocumento();
        theActorInTheSpotlight().remember("numeroDocumento", numeroDocumento);
        theActorInTheSpotlight().attemptsTo(
                RealizarConsultaBasica.porNumeroDocumento(numeroDocumento)
        );
    }
    @Then("el usuario visualiza un mensaje que indica que no hay resultados")
    public void el_usuario_visualiza_un_mensaje_que_indica_que_no_hay_resultados() {
       /* theActorInTheSpotlight().should(
                seeThat("El paciente consultado no existe y se muestra el mensaje correspondiente",
                        ValidarPacienteNoExistente.enElSistem()
                )
        );*/
    }
    @When("el usuario decide registrar un nuevo paciente")
    public void el_usuario_decide_registrar_un_nuevo_paciente() {
        theActorInTheSpotlight().attemptsTo(
                RegistrarNumeroDocumento.pacienteNuevo()
        );
    }
    @When("ingresa la información requerida del paciente en todas las secciones del formulario de registro")
    public void ingresa_la_información_requerida_del_paciente() {
        theActorInTheSpotlight().attemptsTo(
                RegistrarDatosBasicos.conDatosDinamicos(),
                RegistrarDatosUbicacion.delPaciente(),
                RegistrarAntecedentesMedicos.conDatos(),
                RegistrarDatosComplementarios.conDatosDinamicos(),
                //RegistrarDatosMadre.conDatosDinamicos(),
                GuardarDatosPaciente.enCSV()
        );

    }
    @Then("el sistema valida la información ingresada")
    public void el_sistema_valida_la_información_ingresada() {

    }
    @Then("permite avanzar en el proceso de registro")
    public void permite_avanzar_en_el_proceso_de_registro() {

    }
    @When("el usuario confirma el registro del paciente")
    public void el_usuario_confirma_el_registro_del_paciente() {

    }
    @Then("el sistema registra el paciente exitosamente")
    public void el_sistema_registra_el_paciente_exitosamente() {

    }
    @Then("muestra un mensaje de confirmación")
    public void muestra_un_mensaje_de_confirmación() {

    }


    @Then("el sistema registra el paciente exitosamente y muestra un mensaje de confirmación")
    public void elSistemaRegistraElPacienteExitosamenteYMuestraUnMensajeDeConfirmación() {
        theActorInTheSpotlight().attemptsTo(
               // Ensure.that(ValidarRegistroPaciente.exitoso()).isTrue()
        );
    }

    @After
    public void tearDown() {
        Actor actor = OnStage.theActorInTheSpotlight();

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        driver.terminateApp("co.gov.sispropreprod.apppaiweb");
    }

}
