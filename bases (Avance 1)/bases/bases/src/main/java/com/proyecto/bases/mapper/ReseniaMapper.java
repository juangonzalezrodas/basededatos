package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.ReseniaDTO;
import com.proyecto.bases.model.ReseñasModel;

import java.util.stream.Collectors;

@Component
public class ReseniaMapper {

    @Autowired
    private ArchivoAdjuntoMapper archivoAdjuntoMapper;

    public ReseniaDTO toDTO(ReseñasModel resenia) {
        if (resenia == null) {
            return null;
        }
        
        return new ReseniaDTO(
            resenia.getId() != null ? resenia.getId().toHexString() : null,
            resenia.getCalificacion(),
            resenia.getOpinionEscrita(),
            resenia.getLibroId() != null ? resenia.getLibroId().toHexString() : null,
            resenia.getUsuarioId() != null ? resenia.getUsuarioId().toHexString() : null,
            resenia.getArchivosAdjuntos() != null ? 
                resenia.getArchivosAdjuntos().stream()
                    .map(archivoAdjuntoMapper::toDTO)
                    .collect(Collectors.toList()) : null,
            resenia.getVotosUtiles() != null ?
                resenia.getVotosUtiles().stream()
                    .map(ObjectId::toHexString)
                    .collect(Collectors.toList()) : null
        );
    }

    public ReseñasModel toEntity(ReseniaDTO reseniaDTO) {
        if (reseniaDTO == null) {
            return null;
        }
        
        ReseñasModel resenia = new ReseñasModel();
        if (reseniaDTO.getId() != null && !reseniaDTO.getId().isEmpty()) {
            resenia.setId(new ObjectId(reseniaDTO.getId()));
        }
        resenia.setCalificacion(reseniaDTO.getCalificacion());
        resenia.setOpinionEscrita(reseniaDTO.getOpinionEscrita());
        
        if (reseniaDTO.getLibroId() != null && !reseniaDTO.getLibroId().isEmpty()) {
            resenia.setLibroId(new ObjectId(reseniaDTO.getLibroId()));
        }
        
        if (reseniaDTO.getUsuarioId() != null && !reseniaDTO.getUsuarioId().isEmpty()) {
            resenia.setUsuarioId(new ObjectId(reseniaDTO.getUsuarioId()));
        }
        
        if (reseniaDTO.getArchivosAdjuntos() != null) {
            resenia.setArchivosAdjuntos(
                reseniaDTO.getArchivosAdjuntos().stream()
                    .map(archivoAdjuntoMapper::toEntity)
                    .collect(Collectors.toList())
            );
        }
        
        if (reseniaDTO.getVotosUtiles() != null) {
            resenia.setVotosUtiles(
                reseniaDTO.getVotosUtiles().stream()
                    .map(ObjectId::new)
                    .collect(Collectors.toList())
            );
        }
        
        return resenia;
    }
}