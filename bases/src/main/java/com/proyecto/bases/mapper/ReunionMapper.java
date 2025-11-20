package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;
import java.util.List;
import com.proyecto.bases.dto.ReunionDTO;
import com.proyecto.bases.dto.ArchivoAdjuntoDTO;
import com.proyecto.bases.model.ReunionesModel;
import com.proyecto.bases.model.ArchivoAdjunto;

import java.util.stream.Collectors;

@Component
public class ReunionMapper {

    public ReunionDTO toDTO(ReunionesModel reunion) {
        if (reunion == null) {
            return null;
        }
        
        List<ArchivoAdjuntoDTO> archivosDTO = null;
        if (reunion.getArchivosAdjuntos() != null) {
            archivosDTO = reunion.getArchivosAdjuntos().stream()
                    .map(this::mapArchivoToDTO)
                    .collect(Collectors.toList());
        }
        
        return new ReunionDTO(
            reunion.getId() != null ? reunion.getId().toHexString() : null,
            reunion.getFechaHora(),
            reunion.getModalidad(),
            reunion.getLugarEnlace(),
            reunion.getListaAsistentes() != null ? 
                reunion.getListaAsistentes().stream()
                    .map(ObjectId::toHexString)
                    .collect(Collectors.toList()) : null,
            archivosDTO,
            reunion.getLibroDiscutido() != null ? reunion.getLibroDiscutido().toHexString() : null
        );
    }

    public ReunionesModel toEntity(ReunionDTO reunionDTO) {
        if (reunionDTO == null) {
            return null;
        }
        
        ReunionesModel reunion = new ReunionesModel();
        if (reunionDTO.getId() != null && !reunionDTO.getId().isEmpty()) {
            reunion.setId(new ObjectId(reunionDTO.getId()));
        }
        reunion.setFechaHora(reunionDTO.getFechaHora());
        reunion.setModalidad(reunionDTO.getModalidad());
        reunion.setLugarEnlace(reunionDTO.getLugarEnlace());
        
        if (reunionDTO.getListaAsistentes() != null) {
            reunion.setListaAsistentes(
                reunionDTO.getListaAsistentes().stream()
                    .map(ObjectId::new)
                    .collect(Collectors.toList())
            );
        }
        
        if (reunionDTO.getArchivosAdjuntos() != null) {
            reunion.setArchivosAdjuntos(
                reunionDTO.getArchivosAdjuntos().stream()
                    .map(this::mapArchivoToEntity)
                    .collect(Collectors.toList())
            );
        }
        
        if (reunionDTO.getLibroDiscutido() != null && !reunionDTO.getLibroDiscutido().isEmpty()) {
            reunion.setLibroDiscutido(new ObjectId(reunionDTO.getLibroDiscutido()));
        }
        
        return reunion;
    }

    private ArchivoAdjuntoDTO mapArchivoToDTO(ArchivoAdjunto archivo) {
        return new ArchivoAdjuntoDTO(archivo.getNombre(), archivo.getUrl());
    }

    private ArchivoAdjunto mapArchivoToEntity(ArchivoAdjuntoDTO archivoDTO) {
        return new ArchivoAdjunto(archivoDTO.getNombre(), archivoDTO.getUrl());
    }
}