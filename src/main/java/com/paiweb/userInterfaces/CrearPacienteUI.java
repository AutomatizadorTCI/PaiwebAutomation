package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class CrearPacienteUI extends PageObject {



    public static final Target INPUT_LISTA = Target.the("INPUT OR LISTA PARA SELECCIONAR {0}")
            .locatedBy(("//input[@id='{0}']")); // create-patient-tipo-documento,
    // datos-basicos-numero-documento, ubication-pais-residencia, 'ubication-municipio-residencia
    //ubication-municipio-residencia, ubication-comuna-localidad, ubication-barrio, ubication-telefono, ubication-direccion
    // medical-history-contraindicacion, medical-history-reaccion
    // complementary-genero, complementary-orientacion-sexua,
    //complementary-regimen-afiliacion, complementary-aseguradora
    // complementary-pertenencia-etnica

    public static final String BTN_CONTINUAR_REGISTRO_PACIENTE = "//button[@type='button']";

    public static final Target OPTION_LIST = Target.the("OPCION {0} DE LA LISTA")
            .locatedBy(("//span[normalize-space()='{0}']")); //mat-option-2034 -> Cedula ,mat-option-3972 -> COLOMBIA,


   public static final Target BTN_CONTINUAR = Target.the("Boton {0} registro paciente")
            .locatedBy(("//button[@type='{0}']")); //button, submit


    public static final Target TITLE_DATOS_UBI = Target.the("Titulo seccion datos basicos ubicacion")
            .locatedBy(("//p[@class='fontPrincipal tituloFormulario']"));

    public static final Target TEXT_AREA = Target.the("Input {0} para ingresar observaciones")
            .locatedBy(("//textarea[@id='{0}']"));

    public static final Target RADIO_BUTTON = Target.the("Radio Button para la pregunta {0}")
            .locatedBy(("(//span[@class='marca-verificacion fontPrincipal tamanoLetraFormulario']){0}"));


    public static final Target MODAL_CONFIRM_REGISTRO = Target.the("Modal Confirmacion registro")
            .locatedBy(("//div[@class='flex-1 order-2 min-w-0 alert-messages-scroll']"));

    public static final Target BTN_REGISTAR_PACIENTE = Target.the("Boton para registrar paciente nuevo")
            .locatedBy(("////button[normalize-space()='Registrar paciente nuevo']"));

    public static final Target DATA_PICK_YEAR = Target.the("Lista de años del datapicker")
            .locatedBy(("//android.widget.TextView[@resource-id=\"android:id/date_picker_header_year\"]"));

    public static final Target DATA_PICK_YEAR_DINAMICO = Target.the("Año del datapicker")
            .locatedBy("//android.widget.TextView[@resource-id='android:id/text1' and @text='{0}']");


    public static final Target BTN_CONFIRMAR_FECHA = Target.the("Boton para confirmar fecha en datapicker")
            .locatedBy(("//android.widget.Button[@resource-id=\"android:id/button1\"]"));


}
