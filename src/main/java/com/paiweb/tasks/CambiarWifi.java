package com.paiweb.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

public class CambiarWifi implements Task {

    private final boolean activar;

    public CambiarWifi(boolean activar) {
        this.activar = activar;
    }

    public static CambiarWifi activar() {
        return Tasks.instrumented(CambiarWifi.class, true);
    }

    public static CambiarWifi desactivar() {
        return Tasks.instrumented(CambiarWifi.class, false);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        try {
            boolean wifiActual = driver.getConnection().isWiFiEnabled();

            if (activar && !wifiActual) {
                driver.toggleWifi();
            } else if (!activar && wifiActual) {
                driver.toggleWifi();
            }

        } catch (Exception e) {
            throw new RuntimeException("Error cambiando el estado del WiFi", e);
        }
    }
}