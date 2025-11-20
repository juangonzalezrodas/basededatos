package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.MensajeDTO;
import com.proyecto.bases.model.MensajesModel;

@Component
public class MensajeMapper {

    public MensajeDTO toDTO(MensajesModel mensaje) {
        if (mensaje == null) {
            return null;
        }
        
        return new MensajeDTO(
            mensaje.getId() != null ? mensaje.getId().toHexString() : null,
            mensaje.getIdForo() != null ? mensaje.getIdForo().toHexString() : null,
            mensaje.getIdUsuario() != null ? mensaje.getIdUsuario().toHexString() : null,
            mensaje.getContenido(),
            mensaje.getIdMensPadre() != null ? mensaje.getIdMensPadre().toHexString() : null,
            mensaje.getNivel(),
            mensaje.getFechaMens()
        );
    }

    public MensajesModel toEntity(MensajeDTO mensajeDTO) {
        if (mensajeDTO == null) {
            return null;
        }
        
        MensajesModel mensaje = new MensajesModel();
        if (mensajeDTO.getId() != null && !mensajeDTO.getId().isEmpty()) {
            mensaje.setId(new ObjectId(mensajeDTO.getId()));
        }
        
        if (mensajeDTO.getIdForo() != null && !mensajeDTO.getIdForo().isEmpty()) {
            mensaje.setIdForo(new ObjectId(mensajeDTO.getIdForo()));
        }
        
        if (mensajeDTO.getIdUsuario() != null && !mensajeDTO.getIdUsuario().isEmpty()) {
            mensaje.setIdUsuario(new ObjectId(mensajeDTO.getIdUsuario()));
        }
        
        mensaje.setContenido(mensajeDTO.getContenido());
        
        if (mensajeDTO.getIdMensPadre() != null && !mensajeDTO.getIdMensPadre().isEmpty()) {
            mensaje.setIdMensPadre(new ObjectId(mensajeDTO.getIdMensPadre()));
        }
        
        mensaje.setNivel(mensajeDTO.getNivel());
        mensaje.setFechaMens(mensajeDTO.getFechaMens());
        
        return mensaje;
    }
}