package com.javafrob.primerapi.medico;

import com.javafrob.primerapi.direccion.DatosDireccion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DatosRegistroMedico(
        @NotBlank String nombre,
        @NotBlank @Email String email,
        @NotBlank String telefono,
        @NotBlank @Pattern(regexp = "\\d{8}") String documento,
        @NotNull Especialidad especialidad, //Enum y spring ya sabe tratar las enum
        @NotNull @Valid DatosDireccion direccion  //record
) {
}
