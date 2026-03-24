package com.javafrob.primerapi.controller;

import com.javafrob.primerapi.medico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/medicos")
@RestController
public class MedicoController {

    @Autowired
    private MedicoRepository repository;

    @Transactional
    @PostMapping
    public void registrar(@RequestBody @Valid DatosRegistroMedico json){ //ese json es el body de la peticion
        //System.out.println(json);
        repository.save(new Medico(json));
    }

    @GetMapping()
    public Page<DatosListaMedico> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginancion){
        return repository.findAllByActivoTrue(paginancion).map(DatosListaMedico::new);
        //repository.findAll().stream().map(DatosListaMedico::new).toList();
    }

    @Transactional
    @PutMapping()
    public void actualizar(@RequestBody @Valid DatosUpdateMedico datos){
        var medico = repository.getReferenceById(datos.id());

        medico.actualizarInfornmacion(datos);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        //repository.deleteById(id);
        var medico = repository.getReferenceById(id);
        medico.desactivarMedico();
    }

}
