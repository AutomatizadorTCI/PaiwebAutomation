package com.paiweb.utils;

import com.opencsv.CSVReader;
import com.paiweb.models.User;

import java.io.InputStreamReader;
import java.util.*;

public class ReadData {

    public static User buscarUsuarioPorEscenario(String escenario) {

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(
                        Objects.requireNonNull(
                                ReadData.class.getResourceAsStream("/Data/data.csv")
                        )
                )
        )) {

            String[] header = reader.readNext(); // 👈 leer encabezado
            if (header == null) return null;

            Map<String, Integer> indexMap = new HashMap<>();

            for (int i = 0; i < header.length; i++) {
                indexMap.put(header[i].trim().toLowerCase(), i);
            }

            String[] linea;

            while ((linea = reader.readNext()) != null) {

                String escenarioCSV = getValue(linea, indexMap, "escenario");

                if (escenarioCSV.equalsIgnoreCase(escenario.trim())) {

                    User usuario = new User();

                    usuario.setEscenario(escenarioCSV);
                    usuario.setNumeroDocumento(getValue(linea, indexMap, "numerodocumento"));
                    usuario.setContrasena(getValue(linea, indexMap, "contrasena"));
                    usuario.setTipoDocumento(getValue(linea, indexMap, "tipodocumento"));
                    usuario.setNombre(getValue(linea, indexMap, "nombre"));
                    usuario.setFechaNacimiento(getValue(linea, indexMap, "fechanacimiento"));

                    return usuario;
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo CSV", e);
        }

        return null;
    }

    private static String getValue(String[] linea, Map<String, Integer> indexMap, String campo) {
        Integer index = indexMap.get(campo.toLowerCase());

        if (index == null || index >= linea.length) {
            return "";
        }

        return linea[index].trim();
    }
}