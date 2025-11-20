package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.ReunionDTO;
import com.proyecto.bases.mapper.ReunionMapper;
import com.proyecto.bases.service.IReunionesService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reuniones")
@CrossOrigin(origins = "*")
public class ReunionesController {

    @Autowired
    private IReunionesService reunionesService;

    @Autowired
    private ReunionMapper reunionMapper;

    @GetMapping
    public ResponseEntity<List<ReunionDTO>> obtenerTodasReuniones() {
        List<ReunionDTO> reuniones = reunionesService.listarReuniones()
                .stream()
                .map(reunionMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(reuniones);
    }

@GetMapping("/{id}")
public ResponseEntity<ReunionDTO> obtenerReunionPorId(@PathVariable String id) {
    try {
        // CONVERTIR String a ObjectId
        ObjectId objectId = new ObjectId(id);
        var reunion = reunionesService.buscarReunionPorId(objectId); // ← Ahora pasa ObjectId
        return ResponseEntity.ok(reunionMapper.toDTO(reunion));
    } catch (Exception e) {
        return ResponseEntity.notFound().build();
    }
}

    @PostMapping
    public ResponseEntity<ReunionDTO> crearReunion(@RequestBody ReunionDTO reunionDTO) {
        try {
            var reunion = reunionMapper.toEntity(reunionDTO);
            var nuevaReunion = reunionesService.crearReunion(reunion);
            return ResponseEntity.ok(reunionMapper.toDTO(nuevaReunion));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReunionDTO> actualizarReunion(@PathVariable String id, @RequestBody ReunionDTO reunionDTO) {
        try {
            reunionDTO.setId(id);
            var reunion = reunionMapper.toEntity(reunionDTO);
            var reunionActualizada = reunionesService.crearReunion(reunion);
            return ResponseEntity.ok(reunionMapper.toDTO(reunionActualizada));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReunion(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}