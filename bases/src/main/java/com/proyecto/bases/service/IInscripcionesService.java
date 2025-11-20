package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.InscripcionesModel;

public interface IInscripcionesService {
    InscripcionesModel crearInscripcion(InscripcionesModel inscripcion);
    List<InscripcionesModel> listarInscripciones();
    InscripcionesModel buscarInscripcionPorId(ObjectId id);
}
