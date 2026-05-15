package com.paiweb.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

public class CambiarANativo implements Task {

    public static CambiarANativo desdeWebView() {
        return Tasks.instrumented(CambiarANativo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriver facade = BrowseTheWeb.as(actor).getDriver();
        WebDriver realDriver = ((WebDriverFacade) facade).getProxiedDriver();
        AndroidDriver driver = (AndroidDriver) realDriver;

        System.out.println("📌 Contextos disponibles: " + driver.getContextHandles());
        System.out.println("📌 Contexto actual: " + driver.getContext());

        // 🔄 cambiar directamente
        driver.context("NATIVE_APP");

        System.out.println("✅ Cambiado a NATIVE_APP");
    }
}