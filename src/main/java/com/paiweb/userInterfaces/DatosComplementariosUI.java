package com.paiweb.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

public class DatosComplementariosUI extends PageObject {

    public static final Target LIST_REGIMEN = Target.the("Lista regimenes de afiliacion")
            .locatedBy(("//input[@id='complementary-regimen-afiliacion']"));
    public static final Target LIST_EPS = Target.the("Lista EPS")
            .locatedBy(("//input[@id='complementary-aseguradora']"));
    public static final Target LIST_ETNIAS = Target.the("Lista Etnias")
            .locatedBy(("//input[@id='complementary-pertenencia-etnica']"));
    public static final Target RD_BTN_DESPLAZADO = Target.the("Raddio button desplazado")
            .locatedBy(("//body[1]/app-root[1]/app-create-patient[1]/div[1]/div[1]/div[1]/div[2]/app-data-complementary[1]/form[1]/div[1]/div[3]/div[4]/div[2]/label[2]/span[1]\n")); //mat-option-2034 -> Cedula ,mat-option-3972 -> COLOMBIA,
    public static final Target RD_BTN_DISCAPACIDAD = Target.the("Raddio button DISCAPACIDAD")
            .locatedBy(("//body[1]/app-root[1]/app-create-patient[1]/div[1]/div[1]/div[1]/div[2]/app-data-complementary[1]/form[1]/div[1]/div[3]/div[5]/div[2]/label[2]/span[1]\n"));
    public static final Target RD_BTN_VICTIMA = Target.the("Raddio button Victima de conflicto")
            .locatedBy(("//body[1]/app-root[1]/app-create-patient[1]/div[1]/div[1]/div[1]/div[2]/app-data-complementary[1]/form[1]/div[1]/div[3]/div[6]/div[2]/label[2]/span[1]\n"));
    public static final Target RD_BTN_ESTUDIOS = Target.the("Raddio button estudios")
            .locatedBy(("//body[1]/app-root[1]/app-create-patient[1]/div[1]/div[1]/div[1]/div[2]/app-data-complementary[1]/form[1]/div[1]/div[3]/div[7]/div[2]/label[2]/span[1]\n"));
    public static final Target BTN_CONTINUAR = Target.the("BTN CONTINUAR")
            .locatedBy(("//button[@type='submit']"));
    public static final Target CHECKBOX = Target.the("Checkbox para agregar responsable del menor")
            .locatedBy(("//span[@class='checkmark']"));



}
