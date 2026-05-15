package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class DashboardUI extends PageObject {

    public static final Target BTN_DESCARGAR_DATOS = Target.the("Boton descargar datos maestros")
            .locatedBy(("//span[normalize-space()='Descarga Datos Maestros']"));

    public static final Target BANNER_ACTUALIZACION = Target.the("Banner actualizacion de datos")
            .locatedBy(("//span[normalize-space()='Última actualización de']"));

    public static final Target MENSAJE_MODAL = Target.the("Mensaje sesion activa")
            .locatedBy(("xpath: //p[contains(text(),'Se ha detectado que existe una sesión activa')]"));

    public static final Target TITLE_MODAL_SINCRONIZACION = Target.the("Titulo Modal sincronizacion")
            .locatedBy(("//h2[normalize-space()='Sincronización exitosa']"));

    public static final Target MENSAJE_MODAL_SINCRONIZACION = Target.the("Mensaje sincronizacion")
            .locatedBy(("//p[@class=\"font-['Work_Sans'] text-center text-xl text-[#707070] mb-2\"]"));


}
