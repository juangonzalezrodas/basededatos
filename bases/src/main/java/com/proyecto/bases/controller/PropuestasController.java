package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.PropuestaDTO;
import com.proyecto.bases.mapper.PropuestaMapper;
import com.proyecto.bases.service.IPropuestasService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/propuestas")
@CrossOrigin(origins = "*")
public class PropuestasController {

    @Autowired
    private IPropuestasService propuestasService;

    @Autowired
    private PropuestaMapper propuestaMapper;

    @GetMapping
    public ResponseEntity<List<PropuestaDTO>> obtenerTodasPropuestas() {
        List<PropuestaDTO> propuestas = propuestasService.listarPropuestas()
                .stream()
                .map(propuestaMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(propuestas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropuestaDTO> obtenerPropuestaPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var propuesta = propuestasService.buscarPropuestaPorId(objectId);
            return ResponseEntity.ok(propuestaMapper.toDTO(propuesta));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<PropuestaDTO> crearPropuesta(@RequestBody PropuestaDTO propuestaDTO) {
        try {
            var propuesta = propuestaMapper.toEntity(propuestaDTO);
            var nuevaPropuesta = propuestasService.crearPropuesta(propuesta);
            return ResponseEntity.ok(propuestaMapper.toDTO(nuevaPropuesta));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropuestaDTO> actualizarPropuesta(@PathVariable String id, @RequestBody PropuestaDTO propuestaDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            propuestasService.buscarPropuestaPorId(objectId);
            
            propuestaDTO.setId(id);
            var propuesta = propuestaMapper.toEntity(propuestaDTO);
            var propuestaActualizada = propuestasService.crearPropuesta(propuesta);
            return ResponseEntity.ok(propuestaMapper.toDTO(propuestaActualizada));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPropuesta(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}