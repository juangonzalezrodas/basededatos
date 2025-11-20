package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.UsuarioDTO;
import com.proyecto.bases.model.UsuariosModel;

@Component
public class UsuarioMapper {

    public UsuarioDTO toDTO(UsuariosModel usuario) {
        if (usuario == null) {
            return null;
        }
        
        return new UsuarioDTO(
            usuario.getId() != null ? usuario.getId().toHexString() : null,
            usuario.getNombreCompleto(),
            usuario.getEdad(),
            usuario.getOcupacion(),
            usuario.getCorreoElectronico(),
            usuario.getNumeroTelefono(),
            usuario.getRol()
        );
    }

    public UsuariosModel toEntity(UsuarioDTO usuarioDTO) {
        if (usuarioDTO == null) {
            return null;
        }
        
        UsuariosModel usuario = new UsuariosModel();
        if (usuarioDTO.getId() != null && !usuarioDTO.getId().isEmpty()) {
            usuario.setId(new ObjectId(usuarioDTO.getId()));
        }
        usuario.setNombreCompleto(usuarioDTO.getNombreCompleto());
        usuario.setEdad(usuarioDTO.getEdad());
        usuario.setOcupacion(usuarioDTO.getOcupacion());
        usuario.setCorreoElectronico(usuarioDTO.getCorreoElectronico());
        usuario.setNumeroTelefono(usuarioDTO.getNumeroTelefono());
        usuario.setRol(usuarioDTO.getRol());
        
        return usuario;
    }
}