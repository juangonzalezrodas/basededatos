package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.LibroDTO;
import com.proyecto.bases.mapper.LibroMapper;
import com.proyecto.bases.service.ILibrosService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*")
public class LibrosController {

    @Autowired
    private ILibrosService librosService;

    @Autowired
    private LibroMapper libroMapper;

    @GetMapping
    public ResponseEntity<List<LibroDTO>> obtenerTodosLibros() {
        List<LibroDTO> libros = librosService.listarLibros()
                .stream()
                .map(libroMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> obtenerLibroPorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id); // ← Conversión
            var libro = librosService.buscarLibroPorId(objectId);
            return ResponseEntity.ok(libroMapper.toDTO(libro));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<LibroDTO> crearLibro(@RequestBody LibroDTO libroDTO) {
        try {
            var libro = libroMapper.toEntity(libroDTO);
            var nuevoLibro = librosService.crearLibro(libro);
            return ResponseEntity.ok(libroMapper.toDTO(nuevoLibro));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroDTO> actualizarLibro(@PathVariable String id, @RequestBody LibroDTO libroDTO) {
        try {
            libroDTO.setId(id);
            var libro = libroMapper.toEntity(libroDTO);
            var libroActualizado = librosService.crearLibro(libro); // Temporal - necesitamos actualizar servicio
            return ResponseEntity.ok(libroMapper.toDTO(libroActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable String id) {
        try {
            // Temporal - necesitamos agregar eliminar en servicio
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}