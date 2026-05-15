package com.paiweb.utils;

import com.github.javafaker.Faker;

import java.util.Locale;
import java.util.Random;

public class DataGenerator {

    private static final Faker faker = new Faker(new Locale("es"));
    private static final Random random = new Random();

    public static String generarNumeroDocumento() {
        return String.valueOf(100000000 + random.nextInt(900000000));
    }

    public static String generarNombre() {
        return faker.name().firstName();
    }

    public static String generarApellido() {
        return faker.name().lastName();
    }

    public static String generarFechaNacimiento() {
        return "01/01/1990"; // puedes hacerlo dinámico luego si quieres
    }

    public static String generarTipoDocumento() {
        return "CC: Cédula de ciudadanía"; // o random si tienes más opciones
    }

    public static String generarNumeroCelular() {
        return faker.number().digits(10);
    }

    public static String generarDireccion() {
        return faker.address().streetAddress();
    }
}