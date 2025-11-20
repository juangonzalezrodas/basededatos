package com.proyecto.bases.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.ArchivoAdjuntoDTO;
import com.proyecto.bases.model.ArchivoAdjunto;

@Component
public class ArchivoAdjuntoMapper {

    public ArchivoAdjuntoDTO toDTO(ArchivoAdjunto archivo) {
        if (archivo == null) {
            return null;
        }
        return new ArchivoAdjuntoDTO(archivo.getNombre(), archivo.getUrl());
    }

    public ArchivoAdjunto toEntity(ArchivoAdjuntoDTO archivoDTO) {
        if (archivoDTO == null) {
            return null;
        }
        return new ArchivoAdjunto(archivoDTO.getNombre(), archivoDTO.getUrl());
    }
}