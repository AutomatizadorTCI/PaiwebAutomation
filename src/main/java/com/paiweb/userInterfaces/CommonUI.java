package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class CommonUI extends PageObject {

    public static final Target BUTTON = Target.the("Boton {0}")
            .locatedBy(("//button[normalize-space()='{0}']"));

    public static final Target GENERIC_SELECT_LIST = Target.the("Lista para seleccionar {0}")
            .locatedBy(("//input[@placeholder='Seleccione']"));
    public static final Target GENERIC_OPTION_LIST = Target.the("Opcion {0} en la lista")
            .locatedBy(("//span[normalize-space()='{0}']"));

    public static final Target FIRST_OPTION =
            Target.the("Primera opción de la lista visible")
                    .locatedBy("((//div[contains(@class,'cdk-overlay-pane')]//mat-option)[1]");

}
