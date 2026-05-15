package com.paiweb.userInterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class ConsultaUI extends PageObject {

    public static final Target BTN_CONSULTAR_REGISTRAR = Target.the("Input para ingresar numero identificacion del paciente")
            .locatedBy(("//span[normalize-space()='Consulte o Registre Pacientes']"));

    public static final Target INPUT_DOCUMENTO = Target.the("Input para ingresar numero identificacion del paciente")
            .locatedBy(("//input[@id='consult-numero-identificacion']"));

    public static final Target BTN_CONSULTAR = Target.the("Boton para consultar paciente")
            .locatedBy(("//button[@class='btn btn-consultar']"));

    public static final Target BTN_CONSULTA_AVANZADA = Target.the("Boton para consulta avanzada de paciente")
            .locatedBy(("//button[@class='btn btn-autorizar']"));

    public static final Target MODAL_PACI_NO_EXIS = Target.the("Mensaje Modal paciente no existe")
            .locatedBy(("//div[@class='flex-1 order-2 min-w-0 alert-messages-scroll']"));

    public static final Target INPUT_TIPO_DOCUMENTO = Target.the("Input para ingresar tipo identificacion del paciente")
            .locatedBy(("//input[@id='consult-tipo-documento']"));

}
