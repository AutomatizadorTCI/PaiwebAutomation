package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ComplementaryUI {

    public static final Target FIRST_OPTION =
            Target.the("Primera opción visible")
                    .locatedBy("(//mat-option[contains(@class,'mat-mdc-option')]//span)[1]");


    public static final Target OPTION_AUTOCOMPLETE =
            Target.the("Opción {0}")
                    .locatedBy("//mat-option//span[contains(text(),'{0}')]");

    public static final Target INPUT_GENERO =
            Target.the("Género")
                    .locatedBy("//input[@formcontrolname='genero']");

    public static final Target INPUT_ORIENTACION =
            Target.the("Orientación sexual")
                    .locatedBy("//input[@formcontrolname='orientacionSexual']");

    public static final Target INPUT_REGIMEN =
            Target.the("Régimen afiliación")
                    .locatedBy("//input[@formcontrolname='regimenAfiliacion']");

    public static final Target INPUT_ASEGURADORA =
            Target.the("Aseguradora")
                    .locatedBy("//input[@formcontrolname='aseguradora']");

    public static final Target INPUT_ETNIA =
            Target.the("Pertenencia étnica")
                    .locatedBy("//input[@formcontrolname='pertenenciaEtnica']");

    public static final Target OPTION_LIST = Target.the("OPCION {0} DE LA LISTA")
            .locatedBy(("//span[normalize-space()='{0}']"));


    public static final Target BTN_SI =
            Target.the("Botón SI modal confirmacion Crear paciente")
                    .locatedBy("//button[normalize-space()='Sí']");


    public static final Target MODAL_CREACION =
            Target.the("modal Final al Crear paciente")
                    .locatedBy("//div[@class='bg-white mx-auto mt-1 rounded-xl p-4 w-full']");



    public static final Target MSJ_MODAL_CREACION = Target.the("Mensaje modal de creación paciente")
             .locatedBy(("//h2[normalize-space()='se ha creado satisfactoriamente el paciente:']"));



    public static final Target BTN_CONTINUAR =
            Target.the("Botón continuar")
                    .locatedBy("//button[@type='submit']//p[contains(text(),'Continuar')]");

    // 🔹 Desplazado
    public static final Target RADIO_DESPLAZADO_SI =
            Target.the("Desplazado SI")
                    .locatedBy("//label[.//input[@formcontrolname='desplazado' and @value='SI']]");

    public static final Target RADIO_DESPLAZADO_NO =
            Target.the("Desplazado NO")
                    .locatedBy("//label[.//input[@formcontrolname='desplazado' and @value='NO']]");

    // 🔹 Discapacitado
    public static final Target RADIO_DISCAPACITADO_SI =
            Target.the("Discapacitado SI")
                    .locatedBy("//label[.//input[@formcontrolname='discapacitado' and @value='SI']]");

    public static final Target RADIO_DISCAPACITADO_NO =
            Target.the("Discapacitado NO")
                    .locatedBy("//label[.//input[@formcontrolname='discapacitado' and @value='NO']]");

    // 🔹 Víctima
    public static final Target RADIO_VICTIMA_SI =
            Target.the("Víctima SI")
                    .locatedBy("//label[.//input[@formcontrolname='victimaConflictoArmado' and @value='SI']]");

    public static final Target RADIO_VICTIMA_NO =
            Target.the("Víctima NO")
                    .locatedBy("//label[.//input[@formcontrolname='victimaConflictoArmado' and @value='NO']]");

    // 🔹 Estudia
    public static final Target RADIO_ESTUDIA_SI =
            Target.the("Estudia SI")
                    .locatedBy("//label[.//input[@formcontrolname='estudiaActualmente' and @value='SI']]");

    public static final Target RADIO_ESTUDIA_NO =
            Target.the("Estudia NO")
                    .locatedBy("//label[.//input[@formcontrolname='estudiaActualmente' and @value='NO']]");

}