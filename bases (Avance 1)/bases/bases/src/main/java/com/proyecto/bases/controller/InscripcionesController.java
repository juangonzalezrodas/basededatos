package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.InscripcionDTO;
import com.proyecto.bases.mapper.InscripcionMapper;
import com.proyecto.bases.service.IInscripcionesService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionesController {

    @Autowired
    private IInscripcionesService inscripcionesService;

    @Autowired
    private InscripcionMapper inscripcionMapper;

    @GetMapping
    public ResponseEntity<List<InscripcionDTO>> obtenerTodasInscripciones() {
        List<InscripcionDTO> inscripciones = inscripcionesService.listarInscripciones()
                .stream()
                .map(inscripcionMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(inscripciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscripcionDTO> obtenerInscripcionPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var inscripcion = inscripcionesService.buscarInscripcionPorId(objectId);
            return ResponseEntity.ok(inscripcionMapper.toDTO(inscripcion));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<InscripcionDTO> crearInscripcion(@RequestBody InscripcionDTO inscripcionDTO) {
        try {
            var inscripcion = inscripcionMapper.toEntity(inscripcionDTO);
            var nuevaInscripcion = inscripcionesService.crearInscripcion(inscripcion);
            return ResponseEntity.ok(inscripcionMapper.toDTO(nuevaInscripcion));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<InscripcionDTO> actualizarInscripcion(@PathVariable String id, @RequestBody InscripcionDTO inscripcionDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            inscripcionesService.buscarInscripcionPorId(objectId);
            
            inscripcionDTO.setId(id);
            var inscripcion = inscripcionMapper.toEntity(inscripcionDTO);
            var inscripcionActualizada = inscripcionesService.crearInscripcion(inscripcion);
            return ResponseEntity.ok(inscripcionMapper.toDTO(inscripcionActualizada));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInscripcion(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}