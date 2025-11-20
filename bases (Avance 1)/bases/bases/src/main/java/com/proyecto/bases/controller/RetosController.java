package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.RetoDTO;
import com.proyecto.bases.mapper.RetoMapper;
import com.proyecto.bases.service.IRetosService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/retos")
@CrossOrigin(origins = "*")
public class RetosController {

    @Autowired
    private IRetosService retosService;

    @Autowired
    private RetoMapper retoMapper;

    @GetMapping
    public ResponseEntity<List<RetoDTO>> obtenerTodosRetos() {
        List<RetoDTO> retos = retosService.listarRetos()
                .stream()
                .map(retoMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(retos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RetoDTO> obtenerRetoPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var reto = retosService.buscarRetoPorId(objectId);
            return ResponseEntity.ok(retoMapper.toDTO(reto));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<RetoDTO> crearReto(@RequestBody RetoDTO retoDTO) {
        try {
            var reto = retoMapper.toEntity(retoDTO);
            var nuevoReto = retosService.crearReto(reto);
            return ResponseEntity.ok(retoMapper.toDTO(nuevoReto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RetoDTO> actualizarReto(@PathVariable String id, @RequestBody RetoDTO retoDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            retosService.buscarRetoPorId(objectId);
            
            retoDTO.setId(id);
            var reto = retoMapper.toEntity(retoDTO);
            var retoActualizado = retosService.crearReto(reto);
            return ResponseEntity.ok(retoMapper.toDTO(retoActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReto(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}