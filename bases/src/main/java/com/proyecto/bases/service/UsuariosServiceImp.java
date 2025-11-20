package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.UsuariosModel;
import com.proyecto.bases.repository.IUsuariosRepository;

@Service
public class UsuariosServiceImp implements IUsuariosService {

    @Autowired
    private IUsuariosRepository usuariosRepository;

    @Override
    public UsuariosModel crearUsuario(UsuariosModel usuario) {
        return usuariosRepository.save(usuario);
    }

    @Override
    public List<UsuariosModel> listarUsuarios() {
        return usuariosRepository.findAll();
    }

    @Override
    public UsuariosModel buscarUsuarioPorId(ObjectId id) {
        return usuariosRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Usuario con id " + id + " no encontrado."));
    }

    @Override
    public UsuariosModel actualizarUsuario(ObjectId id, UsuariosModel usuario) {
        // Buscar el usuario existente
        UsuariosModel usuarioExistente = usuariosRepository.findById(id).orElse(null);
        if (usuarioExistente != null) {
            // Actualizar los campos necesarios
            usuario.setId(id); // Mantener el mismo ID
            return usuariosRepository.save(usuario);
        }
        return null; // o puedes lanzar una excepción
    }
    
    @Override
    public void eliminarUsuario(ObjectId id) {
        usuariosRepository.deleteById(id);
    }
}
