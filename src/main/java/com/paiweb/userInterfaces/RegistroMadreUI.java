package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class RegistroMadreUI extends PageObject {

    // 🔹 Tipo documento
    public static final Target INPUT_TIPO_DOCUMENTO = Target.the("Tipo de documento madre")
            .locatedBy("//input[@formcontrolname='documentMother']");

    // 🔹 Número documento
    public static final Target INPUT_NUMERO_DOCUMENTO = Target.the("Número documento madre")
            .locatedBy("//input[@formcontrolname='numberDocumentMother']");

    // 🔹 Primer nombre
    public static final Target INPUT_PRIMER_NOMBRE = Target.the("Primer nombre madre")
            .locatedBy("//input[@formcontrolname='firsNameMother']");

    // 🔹 Segundo nombre
    public static final Target INPUT_SEGUNDO_NOMBRE = Target.the("Segundo nombre madre")
            .locatedBy("//input[@formcontrolname='secondNameMother']");

    // 🔹 Primer apellido
    public static final Target INPUT_PRIMER_APELLIDO = Target.the("Primer apellido madre")
            .locatedBy("//input[@formcontrolname='firsSurnameMother']");

    // 🔹 Segundo apellido
    public static final Target INPUT_SEGUNDO_APELLIDO = Target.the("Segundo apellido madre")
            .locatedBy("//input[@formcontrolname='secondSurnameMother']");

    // 🔹 Email
    public static final Target INPUT_EMAIL = Target.the("Email madre")
            .locatedBy("//input[@formcontrolname='emailMother']");

    // 🔹 Teléfono
    public static final Target INPUT_TELEFONO = Target.the("Teléfono madre")
            .locatedBy("//input[@formcontrolname='phoneMother']");

    // 🔹 Régimen
    public static final Target INPUT_REGIMEN = Target.the("Régimen madre")
            .locatedBy("//input[@formcontrolname='motherRegime']");

    // 🔹 Aseguradora
    public static final Target INPUT_ASEGURADORA = Target.the("Aseguradora madre")
            .locatedBy("//input[@formcontrolname='insuranceMother']");

    // 🔹 Pertenencia étnica
    public static final Target INPUT_ETNIA = Target.the("Pertenencia étnica madre")
            .locatedBy("//input[@formcontrolname='ethnicMother']");

    // 🔹 Radio SI
    public static final Target RADIO_DESPLAZADO_SI = Target.the("Madre desplazada SI")
            .locatedBy("//input[@formcontrolname='desplacedMother' and @value='SI']");

    // 🔹 Radio NO
    public static final Target RADIO_DESPLAZADO_NO = Target.the("Madre desplazada NO")
            .locatedBy("//input[@formcontrolname='desplacedMother' and @value='NO']");

    // 🔹 Botón continuar
    public static final Target BTN_CONTINUAR = Target.the("Botón continuar datos madre")
            .locatedBy("//button[@type='submit']//p[contains(text(),'Continuar')]");

    // 🔥 🔥 🔥 OPCIÓN DINÁMICA PARA AUTOCOMPLETE (MUY IMPORTANTE)
    public static final Target OPTION_AUTOCOMPLETE = Target.the("Opción de lista {0}")
            .locatedBy("//mat-option//span[contains(text(),'{0}')]");

}
