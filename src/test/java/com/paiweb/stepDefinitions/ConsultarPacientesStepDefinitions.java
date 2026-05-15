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
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ConsultarPacientesStepDefinitions {

    @Before
    public void actorConfig() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el {actor} ha iniciado sesion exitosamente y ha descargado los datos maaestro en su dispositivo")
    public void el_usuario_ha_iniciado_sesion_exitosamente_y_ha_descargado_los_datos_maaestro_en_su_dispositivo(Actor actor) {
        theActorInTheSpotlight().attemptsTo(
                CambiarAWebView.desdeLaApk(),
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador(),
                ValidarLogin.exitoso(),
                ValidarMensajeDatosNoSincronizados.enLaPantalla()
                //DescargarDatosMaestro.enElDispositivo(),
               // ValidarDatosMaestroDescargados.enELDispositivo()
        );
    }
    @Given("el usuario se encuentra en el módulo de consulta de pacientes")
    public void el_usuario_se_encuentra_en_el_módulo_de_consulta_de_pacientes() {
            theActorInTheSpotlight().attemptsTo(
                    NavegarAModuloConsulta.dePaciente()
            );
    }
    @When("el realiza una búsqueda basica con datos válidos de un paciente existente")
    public void el_realiza_una_búsqueda_basica_con_datos_válidos_de_un_paciente_existente() {
        theActorInTheSpotlight().attemptsTo(
                RealizarConsultaBasica.porNumeroDocumento(DOCUMENTO_VALIDO)
        );
    }
    @Then("el sistema muestra los resultados de la búsqueda")
    public void el_sistema_muestra_los_resultados_de_la_búsqueda() {

        theActorInTheSpotlight().attemptsTo(
                NavegarTablasResultados.delPacienteConsultado()
        );

        theActorInTheSpotlight().should(
                seeThat("Los resultados de la consulta se muestran correctamente",
                        ValidarResultadosConsultaPaciente.correctamente()
                )
        );
    }

    @Then("el usuario puede visualizar el detalle del paciente en secciones desplegables para facilitar la navegación")
    public void eel_usuario_puede_visualizar_el_detalle_del_paciente_en_secciones_desplegables_para_facilitar_la_navegación() {
            theActorInTheSpotlight().attemptsTo(
                    VerDetalleResultadoConsulta.enSeccionesDesplegables(),
                    DesplegarDetalleDatos.paraCadaSeccion()
            );
    }


    @When("realiza una búsqueda avanzada con datos válidos de un paciente existente")
    public void realizaUnaBúsquedaAvanzadaConDatosVálidosDeUnPacienteExistente() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("el usuario puede visualizar el detalle del paciente")
    public void elUsuarioPuedeVisualizarElDetalleDelPaciente() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @When("realiza una búsqueda avanzada con datos de la madre o cuidador de un paciente existente")
    public void realizaUnaBúsquedaAvanzadaConDatosDeLaMadreOCuidadorDeUnPacienteExistente() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @After
    public void tearDown() {
        Actor actor = OnStage.theActorInTheSpotlight();

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        driver.terminateApp("co.gov.sispropreprod.apppaiweb");
    }

}
