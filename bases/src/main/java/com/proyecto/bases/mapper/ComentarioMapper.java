package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.ComentarioDTO;
import com.proyecto.bases.model.ComentariosModel;

@Component
public class ComentarioMapper {

    public ComentarioDTO toDTO(ComentariosModel comentario) {
        if (comentario == null) {
            return null;
        }
        
        return new ComentarioDTO(
            comentario.getId() != null ? comentario.getId().toHexString() : null,
            comentario.getUsuarioId() != null ? comentario.getUsuarioId().toHexString() : null,
            comentario.getReseñaId() != null ? comentario.getReseñaId().toHexString() : null,
            comentario.getComentario()
        );
    }

    public ComentariosModel toEntity(ComentarioDTO comentarioDTO) {
        if (comentarioDTO == null) {
            return null;
        }
        
        ComentariosModel comentario = new ComentariosModel();
        if (comentarioDTO.getId() != null && !comentarioDTO.getId().isEmpty()) {
            comentario.setId(new ObjectId(comentarioDTO.getId()));
        }
        
        if (comentarioDTO.getUsuarioId() != null && !comentarioDTO.getUsuarioId().isEmpty()) {
            comentario.setUsuarioId(new ObjectId(comentarioDTO.getUsuarioId()));
        }
        
        if (comentarioDTO.getReseñaId() != null && !comentarioDTO.getReseñaId().isEmpty()) {
            comentario.setReseñaId(new ObjectId(comentarioDTO.getReseñaId()));
        }
        
        comentario.setComentario(comentarioDTO.getComentario());
        
        return comentario;
    }
}