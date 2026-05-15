package com.paiweb.interactions;

import io.appium.java_client.AppiumDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class ScrollResponsiveTables implements Interaction {

    private final Target container;
    private final boolean toLeft;

    public ScrollResponsiveTables(Target container, boolean toLeft) {
        this.container = container;
        this.toLeft = toLeft;
    }

    public static ScrollResponsiveTables toLeft(Target container) {
        return Tasks.instrumented(ScrollResponsiveTables.class, container, true);
    }

    public static ScrollResponsiveTables toRight(Target container) {
        return Tasks.instrumented(ScrollResponsiveTables.class, container, false);
    }

    private static AppiumDriver getDriver() {
        WebDriverFacade facade = (WebDriverFacade) ThucydidesWebDriverSupport.getDriver();
        return (AppiumDriver) facade.getProxiedDriver();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebElement element = container.resolveFor(actor);
        AppiumDriver driver = getDriver();

        int intentos = 0;
        int maxSwipes = 5;

        while (intentos < maxSwipes) {

            int startX = element.getLocation().getX() + (int)(element.getSize().width * 0.98);
            int endX   = element.getLocation().getX() + (int)(element.getSize().width * 0.02);

            int y = element.getLocation().getY() + element.getSize().height / 2;

            if (!toLeft) {
                int temp = startX;
                startX = endX;
                endX = temp;
            }

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, intentos + 1);

            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(900), PointerInput.Origin.viewport(), endX, y));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));

            try { Thread.sleep(300); } catch (InterruptedException e) {}

            intentos++;
        }
    }
}