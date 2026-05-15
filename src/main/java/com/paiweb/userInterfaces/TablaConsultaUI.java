package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class TablaConsultaUI extends PageObject {

        public static final Target TITULO_TABLA = Target.the("Titulo de la tabla de resultados de consulta")
            .locatedBy(("//p[@class='fontPrincipal titlePatient tamano-titulos']"));

    public static final Target TABLA_CONSULTA = Target.the("Contenedor de la tabla de resultados de consulta")
            .locatedBy(("(//div[@class='tabla-responsiva tabla-scroll-x'])[1]"));


    public static final Target COLUMNA_NOMBRE = Target.the("Columna Nombre en tabla de resultados de consulta")
            .locatedBy(("//th[normalize-space()='Primer nombre']"));

    public static final Target COLUMNA_VER = Target.the("Columna VER en tabla de resultados de consulta")
            .locatedBy(("//th[normalize-space()='Ver']"));

    public static final Target BTN_VER = Target.the("Boton VER en tabla de resultados de consulta")
            .locatedBy(("//img[@title='Ver']"));


}
