package com.paiweb.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.Set;

public class CambiarAWebView implements Task {

    public static CambiarAWebView desdeLaApk() {
        return Tasks.instrumented(CambiarAWebView.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriver facade = BrowseTheWeb.as(actor).getDriver();

        WebDriver realDriver = ((WebDriverFacade) facade).getProxiedDriver();

        AndroidDriver driver = (AndroidDriver) realDriver;

        long timeout = System.currentTimeMillis() + Duration.ofSeconds(15).toMillis();
        boolean cambiado = false;

        while (System.currentTimeMillis() < timeout) {

            Set<String> contexts = driver.getContextHandles();

            for (String context : contexts) {
                System.out.println("👉 Contexto: " + context);

                if (context.contains("WEBVIEW")) {
                    driver.context(context);
                    System.out.println("✅ Cambiado a: " + context);
                    cambiado = true;
                    break;
                }
            }

            if (cambiado) break;

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        if (!cambiado) {
            throw new RuntimeException("❌ No se encontró WEBVIEW");
        }
    }
}