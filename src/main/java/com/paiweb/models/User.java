package com.paiweb.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String escenario;
    private String numeroDocumento;
    private String contrasena;
    private String tipoDocumento;
    private String nombre;

    public void setTipoDocumento(String tipodocumento) {
    }

    public void setNombre(String nombre) {
    }

    public void setFechaNacimiento(String fechanacimiento) {
    }
}
