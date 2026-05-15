package com.paiweb.utils;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Map;

public class DataWriter {

    private static final String FILE_PATH = "src/test/resources/Data/data.csv";

    public static void escribir(Map<String, String> datos) {

        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             PrintWriter pw = new PrintWriter(fw)) {

            String linea = String.join(",",
                    datos.getOrDefault("escenario", ""),
                    datos.getOrDefault("numeroDocumento", ""),
                    datos.getOrDefault("contrasena", ""),
                    datos.getOrDefault("tipoDocumento", ""),
                    datos.getOrDefault("nombre", ""),
                    datos.getOrDefault("fechaNacimiento", ""),
                    datos.getOrDefault("celular", ""),
                    datos.getOrDefault("direccion", "")


            );

            pw.println(linea);

        } catch (Exception e) {
            throw new RuntimeException("Error escribiendo CSV", e);
        }
    }
}