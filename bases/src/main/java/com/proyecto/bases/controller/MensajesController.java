package com.proyecto.bases.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.MensajeDTO;
import com.proyecto.bases.mapper.MensajeMapper;
import com.proyecto.bases.service.IMensajesService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mensajes")
@CrossOrigin(origins = "*")
public class MensajesController {

    @Autowired
    private IMensajesService mensajesService;

    @Autowired
    private MensajeMapper mensajeMapper;

    @GetMapping
    public ResponseEntity<List<MensajeDTO>> obtenerTodosMensajes() {
        List<MensajeDTO> mensajes = mensajesService.listarMensajes()
                .stream()
                .map(mensajeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(mensajes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MensajeDTO> obtenerMensajePorId(@PathVariable String id) {
        try {
            ObjectId objectId = new ObjectId(id);
            var mensaje = mensajesService.buscarMensajePorId(objectId);
            return ResponseEntity.ok(mensajeMapper.toDTO(mensaje));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<MensajeDTO> crearMensaje(@RequestBody MensajeDTO mensajeDTO) {
        try {
            var mensaje = mensajeMapper.toEntity(mensajeDTO);
            var nuevoMensaje = mensajesService.crearMensaje(mensaje);
            return ResponseEntity.ok(mensajeMapper.toDTO(nuevoMensaje));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MensajeDTO> actualizarMensaje(@PathVariable String id, @RequestBody MensajeDTO mensajeDTO) {
        try {
            ObjectId objectId = new ObjectId(id);
            mensajesService.buscarMensajePorId(objectId);
            
            mensajeDTO.setId(id);
            var mensaje = mensajeMapper.toEntity(mensajeDTO);
            var mensajeActualizado = mensajesService.crearMensaje(mensaje);
            return ResponseEntity.ok(mensajeMapper.toDTO(mensajeActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMensaje(@PathVariable String id) {
        try {
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}