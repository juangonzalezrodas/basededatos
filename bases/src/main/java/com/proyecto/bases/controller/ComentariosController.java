package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.ComentarioDTO;
import com.proyecto.bases.mapper.ComentarioMapper;
import com.proyecto.bases.service.IComentariosService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comentarios")
@CrossOrigin(origins = "*")
public class ComentariosController {

    @Autowired
    private IComentariosService comentariosService;

    @Autowired
    private ComentarioMapper comentarioMapper;

    @GetMapping
    public ResponseEntity<List<ComentarioDTO>> obtenerTodosComentarios() {
        List<ComentarioDTO> comentarios = comentariosService.listarComentarios()
                .stream()
                .map(comentarioMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(comentarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComentarioDTO> obtenerComentarioPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var comentario = comentariosService.buscarComentarioPorId(objectId);
            return ResponseEntity.ok(comentarioMapper.toDTO(comentario));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ComentarioDTO> crearComentario(@RequestBody ComentarioDTO comentarioDTO) {
        try {
            var comentario = comentarioMapper.toEntity(comentarioDTO);
            var nuevoComentario = comentariosService.crearComentario(comentario);
            return ResponseEntity.ok(comentarioMapper.toDTO(nuevoComentario));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComentarioDTO> actualizarComentario(@PathVariable String id, @RequestBody ComentarioDTO comentarioDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            comentariosService.buscarComentarioPorId(objectId);
            
            comentarioDTO.setId(id);
            var comentario = comentarioMapper.toEntity(comentarioDTO);
            var comentarioActualizado = comentariosService.crearComentario(comentario);
            return ResponseEntity.ok(comentarioMapper.toDTO(comentarioActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarComentario(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}