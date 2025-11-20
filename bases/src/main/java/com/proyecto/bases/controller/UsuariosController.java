package com.proyecto.bases.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.UsuarioDTO;
import com.proyecto.bases.mapper.UsuarioMapper;
import com.proyecto.bases.service.IUsuariosService;

import java.util.List;
import java.util.stream.Collectors;
import org.bson.types.ObjectId;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuariosController {

    @Autowired
    private IUsuariosService usuariosService;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> obtenerTodosUsuarios() {
        List<UsuarioDTO> usuarios = usuariosService.listarUsuarios()
                .stream()
                .map(usuarioMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> obtenerUsuarioPorId(@PathVariable String id) {
        try {
            // CONVERTIR String a ObjectId
            ObjectId objectId = new ObjectId(id);
            var usuario = usuariosService.buscarUsuarioPorId(objectId);
            return ResponseEntity.ok(usuarioMapper.toDTO(usuario));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        try {
            var usuario = usuarioMapper.toEntity(usuarioDTO);
            var nuevoUsuario = usuariosService.crearUsuario(usuario);
            return ResponseEntity.ok(usuarioMapper.toDTO(nuevoUsuario));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizarUsuario(@PathVariable String id, @RequestBody UsuarioDTO usuarioDTO) {
        try {
            // CONVERTIR String a ObjectId
            ObjectId objectId = new ObjectId(id);
            usuarioDTO.setId(id);
            var usuario = usuarioMapper.toEntity(usuarioDTO);
            var usuarioActualizado = usuariosService.actualizarUsuario(objectId, usuario);
            return ResponseEntity.ok(usuarioMapper.toDTO(usuarioActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String id) {
        try {
            // CONVERTIR String a ObjectId
            ObjectId objectId = new ObjectId(id);
            usuariosService.eliminarUsuario(objectId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}