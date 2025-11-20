package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.ForoDTO;
import com.proyecto.bases.mapper.ForoMapper;
import com.proyecto.bases.service.IForosService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/foros")
@CrossOrigin(origins = "*")
public class ForosController {

    @Autowired
    private IForosService forosService;

    @Autowired
    private ForoMapper foroMapper;

    @GetMapping
    public ResponseEntity<List<ForoDTO>> obtenerTodosForos() {
        List<ForoDTO> foros = forosService.listarForos()
                .stream()
                .map(foroMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(foros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ForoDTO> obtenerForoPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var foro = forosService.buscarForoPorId(objectId);
            return ResponseEntity.ok(foroMapper.toDTO(foro));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ForoDTO> crearForo(@RequestBody ForoDTO foroDTO) {
        try {
            var foro = foroMapper.toEntity(foroDTO);
            var nuevoForo = forosService.crearForo(foro);
            return ResponseEntity.ok(foroMapper.toDTO(nuevoForo));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ForoDTO> actualizarForo(@PathVariable String id, @RequestBody ForoDTO foroDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            forosService.buscarForoPorId(objectId);
            
            foroDTO.setId(id);
            var foro = foroMapper.toEntity(foroDTO);
            var foroActualizado = forosService.crearForo(foro);
            return ResponseEntity.ok(foroMapper.toDTO(foroActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarForo(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}