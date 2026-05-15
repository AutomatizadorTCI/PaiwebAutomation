package com.paiweb.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class ScrollToYear implements Task {

    private final String year;

    public ScrollToYear(String year) {
        this.year = year;
    }

    public static ScrollToYear hasta(String year) {
        return Tasks.instrumented(ScrollToYear.class, year);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        int maxScrolls = 25;

        for (int i = 0; i < maxScrolls; i++) {

            // 🔍 Validar si ya está visible
            if (!driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='android:id/text1' and @text='" + year + "']"
            )).isEmpty()) {
                return;
            }

            // 🔥 Contenedor real del datepicker
            WebElement list = driver.findElement(By.id("android:id/date_picker_year_picker"));

            // 🔥 Scroll pequeño y controlado
            swipePequeno(driver, list);

            // pequeño delay para estabilidad
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }

        throw new RuntimeException("❌ No se encontró el año: " + year);
    }

    // 🔥 SCROLL PRECISO (W3C Actions)
    private void swipePequeno(AndroidDriver driver, WebElement element) {

        int startX = element.getLocation().getX() + element.getSize().getWidth() / 2;

        // 🔥 INVERTIDO (para bajar el dedo)
        int startY = element.getLocation().getY() + (int)(element.getSize().getHeight() * 0.3);
        int endY   = element.getLocation().getY() + (int)(element.getSize().getHeight() * 0.9);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300),
                PointerInput.Origin.viewport(), startX, endY));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}