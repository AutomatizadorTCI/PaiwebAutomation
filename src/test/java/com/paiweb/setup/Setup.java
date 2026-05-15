package com.paiweb.setup;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class Setup {

    @Managed(driver = "Appium")
    protected WebDriver theMobileDevice;


    public void setupDevice() {

        OnStage.setTheStage(new OnlineCast());
        Actor jose = theActorCalled("Jose");
        jose.can(BrowseTheWeb.with(theMobileDevice));

    }
}