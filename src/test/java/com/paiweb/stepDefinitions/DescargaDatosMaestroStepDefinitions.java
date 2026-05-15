package com.paiweb.stepDefinitions;

import com.paiweb.questions.ValidarResultadosConsultaPaciente;
import com.paiweb.tasks.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.webdriver.WebDriverFacade;

import static com.paiweb.utils.Dictionary.DOCUMENTO_VALIDO;
// ...existing imports...

public class DescargaDatosMaestroStepDefinitions {

    @Before
    public void actorConfig() {
        OnStage.setTheStage(new OnlineCast());
    }

    /**
     * Devuelve el actor en spotlight si existe, o crea uno llamado 'usuario' si no hay ninguno.
     * Evita NullPointerException al usar OnStage.theActorInTheSpotlight() cuando no hay actor.
     */
    private Actor getActor() {
        try {
            return OnStage.theActorInTheSpotlight();
        } catch (Exception e) {
            // Si no existe actor en spotlight, creamos uno por defecto
            return OnStage.theActorCalled("usuario");
        }
    }


    @Given("El usuario ha iniciado sesion exitosamente en la aplicacion PAIWEB")
    public void el_usuario_ha_iniciado_sesion_exitosamente_en_la_aplicacion_paiweb() {
        Actor actor = getActor();
        actor.attemptsTo(
                CambiarAWebView.desdeLaApk(),
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador(),
                ValidarLogin.exitoso()
        );

    }
    @Given("El usuario se encuentra en la pantalla de descarga de datos maestros")
    public void se_encuentra_en_la_pantalla_de_descarga_de_datos_maestros( ) {
        Actor actor = getActor();
        actor.attemptsTo(
                ValidarMensajeDatosNoSincronizados.enLaPantalla()
        );
    }
    @When("El usuario inicia la descarga o sincronizacion de datos maestros")
    public void el_usuario_inicia_la_descarga_o_sincronizacion_de_datos_maestros() {
        Actor actor = getActor();
        actor.attemptsTo(
                DescargarDatosMaestro.enElDispositivo());
    }

    @Then("El sistema al finalizar la descarga muestra un mensaje indicando que la sincronizacion se ha realizado exitosamente")
    public void el_sistema_al_finalizar_la_descarga_muestra_un_mensaje_indicando_que_la_sincronizacion_se_ha_realizado_exitosamente
            () {
        Actor actor = getActor();
        actor.attemptsTo(
                ValidarDatosMaestroDescargados.enELDispositivo());
    }


    @When("se dirige al modulo de consulta de pacientes o registro de pacientes")
    public void seDirigeAlModuloDeConsultaDePacientesORegistroDePacientes() {
        Actor actor = getActor();
        actor.attemptsTo(
                NavegarAModuloConsulta.dePaciente()
        );
    }

    @Then("El usuario puede acceder a los datos maestros descargados sin necesidad de estar conectado a internet")
    public void elUsuarioPuedeAccederALosDatosMaestrosDescargadosSinNecesidadDeEstarConectadoAInternet() {
        Actor actor = getActor();
        actor.attemptsTo(
                RealizarConsultaBasica.porNumeroDocumento(DOCUMENTO_VALIDO),
                NavegarTablasResultados.delPacienteConsultado()
        );
    }

    @Given("El usuario ha iniciado sesion exitosamente en la aplicacion PAIWEB de modo offline")
    public void elUsuarioHaIniciadoSesionExitosamenteEnLaAplicacionPAIWEBDeModoOffline() {
        Actor actor = getActor();
        actor.attemptsTo(
                CambiarAWebView.desdeLaApk(),
                CambiarWifi.desactivar(),
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador(),
                ValidarLogin.exitoso()
        );
    }

    @Given("que el usuario ha realizado la descarga o sincronizacion de datos maestros exitosamente")
    public void queElUsuarioHaRealizadoLaDescargaOSincronizacionDeDatosMaestrosExitosamente() {
        Actor actor = getActor();
        actor.attemptsTo(
                CambiarAWebView.desdeLaApk(),
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador(),
                ValidarLogin.exitoso()
        );
    }


    @When("El usuario intenta descargar nuevamente los datos maestros")
    public void elUsuarioIntentaDescargarNuevamenteLosDatosMaestros() {
       getActor().attemptsTo(
               DescargarDatosMaestro.enElDispositivo()
       );
    }

    @Then("El usuario visualiza un mensaje indicando que no hay datos pendientes por sincronizar")
    public void elUsuarioVisualizaUnMensajeIndicandoQueNoHayDatosPendientesPorSincronizar() {

    }

    @After
    public void tearDown() {
        Actor actor = OnStage.theActorInTheSpotlight();

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        driver.terminateApp("co.gov.sispropreprod.apppaiweb");
    }



}

