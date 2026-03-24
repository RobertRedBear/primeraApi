package com.javafrob.primerapi.paciente;

import com.javafrob.primerapi.direccion.DatosDireccion;
import com.javafrob.primerapi.direccion.Direccion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosUpdatePaciente(
        @NotNull Long id,
        String nombre,
        String telefono,
        DatosDireccion direccion
) {
}
