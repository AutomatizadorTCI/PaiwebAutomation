package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class LoginUI extends PageObject {

    public static final Target INPUT_DOCUMENT_NUMB = Target.the("Input numero de documento")
            .locatedBy(("//input[@formcontrolname='numberDocument']"));
    public static final Target INPUT_PASS = Target.the("Input clave")
            .locatedBy(("//input[@type='password']"));
    public static final Target ERROR_MESSAGE = Target.the("Mensaje de error por credenciales incorrectas")
            .locatedBy(("//h2[normalize-space()='Credenciales Incorrectas']"));
    public static final Target LIST_INSTITUCIONES = Target.the("Lista con las instituciones para el usuario")
            .locatedBy(("//input[@id='institucion-selector']"));


}
