package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.ReseniaDTO;
import com.proyecto.bases.mapper.ReseniaMapper;
import com.proyecto.bases.service.IReseñasService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/resenias")
@CrossOrigin(origins = "*")
public class ReseniasController {

    @Autowired
    private IReseñasService reseniasService;

    @Autowired
    private ReseniaMapper reseniaMapper;

    @GetMapping
    public ResponseEntity<List<ReseniaDTO>> obtenerTodasResenias() {
        List<ReseniaDTO> resenias = reseniasService.listarReseñas()
                .stream()
                .map(reseniaMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resenias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReseniaDTO> obtenerReseniaPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var resenia = reseniasService.buscarReseñaPorId(objectId);
            return ResponseEntity.ok(reseniaMapper.toDTO(resenia));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ReseniaDTO> crearResenia(@RequestBody ReseniaDTO reseniaDTO) {
        try {
            var resenia = reseniaMapper.toEntity(reseniaDTO);
            var nuevaResenia = reseniasService.crearReseña(resenia);
            return ResponseEntity.ok(reseniaMapper.toDTO(nuevaResenia));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReseniaDTO> actualizarResenia(@PathVariable String id, @RequestBody ReseniaDTO reseniaDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            reseniasService.buscarReseñaPorId(objectId);
            
            reseniaDTO.setId(id);
            var resenia = reseniaMapper.toEntity(reseniaDTO);
            var reseniaActualizada = reseniasService.crearReseña(resenia);
            return ResponseEntity.ok(reseniaMapper.toDTO(reseniaActualizada));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarResenia(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}