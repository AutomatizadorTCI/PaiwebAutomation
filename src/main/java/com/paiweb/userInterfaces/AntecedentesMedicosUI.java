package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class AntecedentesMedicosUI extends PageObject {

    // 🔹 Contraindicación
    public static final Target RADIO_ENFERMEDAD_SI =
            Target.the("Contraindicación SI")
                    .locatedBy("//input[@formcontrolname='contraindicacion' and @value='SI']/following-sibling::span");

    public static final Target RADIO_ENFERMEDAD_NO =
            Target.the("Contraindicación NO")
                    .locatedBy("//input[@formcontrolname='contraindicacion' and @value='NO']/following-sibling::span");

    public static final Target LIST_ENFERMEDADES =
            Target.the("Lista enfermedades")
                    .locatedBy("//input[@formcontrolname='idContraindicacion']");

    public static final Target TEXT_ENFERMEDAD =
            Target.the("Observación enfermedad")
                    .locatedBy("//textarea[@formcontrolname='observacionEspecialContraindicacion']");


    // 🔹 Reacción
    public static final Target RADIO_REACCION_SI =
            Target.the("Reacción SI")
                    .locatedBy("//input[@formcontrolname='reaccion' and @value='SI']/following-sibling::span");

    public static final Target RADIO_REACCION_NO =
            Target.the("Reacción NO")
                    .locatedBy("//input[@formcontrolname='reaccion' and @value='NO']/following-sibling::span");

    public static final Target LIST_REACCIONES =
            Target.the("Lista reacciones")
                    .locatedBy("//input[@formcontrolname='idReaccion']");

    public static final Target TEXT_REACCION =
            Target.the("Observación reacción")
                    .locatedBy("//textarea[@formcontrolname='observacionEspecialReaccion']");


    // 🔹 Botones
    public static final Target BTN_AGREGAR =
            Target.the("Agregar")
                    .locatedBy("//button[.//p[contains(text(),'Agregar')]]");

    public static final Target BTN_CONTINUAR =
            Target.the("Continuar")
                    .locatedBy("//button[@type='submit']//p[contains(text(),'Continuar')]");

    public static final Target FIRST_OPTION =
            Target.the("Primera opción autocomplete")
                    .locatedBy("(//mat-option//span)[1]");

    public static final Target FIRST_OPTION_DN =
            Target.the("Primera opción visible")
                    .locatedBy("(//mat-option[contains(@id,'mat-option')]//span)[1]");

    public static final Target BTN_CONFIRMAR_ELIMINAR =
            Target.the("Confirmar eliminación")
                    .locatedBy("//button[normalize-space()='Sí']");

    public static final Target BTN_CANCELAR_ELIMINAR =
            Target.the("Cancelar eliminación")
                    .locatedBy("//button[contains(text(),'Cancelar')]");

    public static final Target BTN_ELIMINAR_ULTIMO =
            Target.the("Eliminar último antecedente")
                    .locatedBy("//app-data-table//tbody//tr[last()]//img[@alt='Eliminar']");

    public static final Target BTN_ELIMINAR_POR_INDICE =
            Target.the("Eliminar antecedente {0}")
                    .locatedBy("(//app-data-table//tbody//img[@alt='Eliminar'])[{0}]");

}
