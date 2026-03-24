package com.javafrob.primerapi.controller;

import com.javafrob.primerapi.paciente.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/pacientes")
@RestController
public class PacienteController {
    @Autowired
    private PacienteRepository repository;


    @Transactional
    @PostMapping
    public void registrarPaciente(@RequestBody @Valid DatosRegistroPaciente jsonPaciente){
        repository.save(new Paciente(jsonPaciente));
    }

    //Listar Pacientes
    @GetMapping
    public Page<DatosListaPacientes> listarPaciente(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginancion){
        /*return repository.findAll(paginancion)
                .map(e-> new DatosListaPacientes(e.getNombre(),e.getEmail(), e.getDocumento()));*/

        //return repository.findAll(paginancion).map(DatosListaPacientes::new);
        return repository.findAllByActivoTrue(paginancion).map(DatosListaPacientes::new);
    }

    @Transactional
    @PutMapping
    public void updatePaciente(@RequestBody @Valid DatosUpdatePaciente datosA){
        var paciente = repository.getReferenceById(datosA.id());
        paciente.actualizarInformacionPaciente(datosA);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public void eliminarPaciente(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        paciente.desactivarPaciente();
    }

}
