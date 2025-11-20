package com.proyecto.bases.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.bases.dto.UsuarioDTO;
import com.proyecto.bases.mapper.UsuarioMapper;
import com.proyecto.bases.service.IUsuariosService;

import java.util.List;
import java.util.stream.Collectors;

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
            var usuario = usuariosService.buscarUsuarioPorId(id);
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
            usuarioDTO.setId(id);
            var usuario = usuarioMapper.toEntity(usuarioDTO);
            var usuarioActualizado = usuariosService.actualizarUsuario(id, usuario);
            return ResponseEntity.ok(usuarioMapper.toDTO(usuarioActualizado));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String id) {
        try {
            usuariosService.eliminarUsuario(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}