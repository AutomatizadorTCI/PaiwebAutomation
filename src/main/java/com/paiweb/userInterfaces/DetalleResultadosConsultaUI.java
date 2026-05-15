package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class DetalleResultadosConsultaUI extends PageObject {

    public static final Target TITLE_DETALLE = Target.the("Titulo Detalle resultados consulta")
            .locatedBy(("//p[@class='fontPrincipal titlePatient tamano-titulos']"));


    public static final Target RADIO_BTN_NO = Target.the("Radio Buton NO, ¿estudia actualmente?")
            .locatedBy(("//div[8]//div[2]//label[2]//span[1]"));


    public static final Target BT_EDIT= Target.the("Titulo Detalle resultados consulta")
            .locatedBy(("//div[@class='accordion-body accordion-bodyBiological open']//button[1]"));


    public static final Target RADIO_BTN_NO_DOS = Target.the("Radio Buton NO, ¿Desplazado?")
            .locatedBy(("//span[@class='checkmark fontPrincipal fontSizeForm']"));

        public static final Target RADIO_BTN_SI = Target.the("Radio Buton SI, ¿Desplazado?")
            .locatedBy(("//span[@class='checkmark']"));

    public static final Target BTN_EDITAR = Target.the("Boton Editar formulario Datos de la madre")
            .locatedBy(("//button[@type='submit']"));


    public static final Target ACORDEON = Target.the("Boton para desplegar el acordeon {0} de los datos")
            .locatedBy(("//p[normalize-space()='{0}']"));







}
