package com.paiweb.stepDefinitions;

import com.paiweb.tasks.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.webdriver.WebDriverFacade;

public class LoginStepDefinitions  {


    @ParameterType(".*")
    public Actor actor(String actorName) {
        return OnStage.theActorCalled(actorName);
    }


    @Before
    public void actorConfig() {
        OnStage.setTheStage(new OnlineCast());
    }



    @Given("El {actor} se encuentra en la página de inicio de sesión")
    public void el_usuario_se_encuentra_en_la_página_de_inicio_de_sesión(Actor actor) {
      actor.attemptsTo(
                 CambiarAWebView.desdeLaApk()
              //AbrirNavegador.abrirNavegador()
      );
    }

    @When("El {actor} ingresa sus credenciales válidas")
    public void el_usuario_ingresa_sus_credenciales_válidas(Actor actor) {
        actor.attemptsTo(
                IngresarCredenciales.validas(),
                ValidarSesionExistente.enOtroNavegador()
        );

    }
    @Then("El {actor} debería ser redirigido a la página de inicio de Paiweb")
    public void el_usuario_debería_ser_redirigido_a_la_página_de_inicio_de_paiweb(Actor actor) {
        actor.attemptsTo(
                ValidarLogin.exitoso()
        );

    }

    @When("El usuario ingresa credenciales inválidas")
    public void elUsuarioIngresaCredencialesInvalidas() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                IngresarCredenciales.invalidas()
        );
    }

    @Then("El usuario debería ver un mensaje de error indicando que las credenciales son incorrectas")
    public void elUsuarioDeberiaVerUnMensajeDeErrorIndicandoQueLasCredencialesSonIncorrectas() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                ValidarLoginFallido.validarLoginFallido()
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
