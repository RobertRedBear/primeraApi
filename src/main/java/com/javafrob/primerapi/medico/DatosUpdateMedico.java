package com.javafrob.primerapi.medico;

import com.javafrob.primerapi.direccion.DatosDireccion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record DatosUpdateMedico(
        @NotNull Long id,
        String nombre,
        String telefono,
        DatosDireccion direccion
) {

}
