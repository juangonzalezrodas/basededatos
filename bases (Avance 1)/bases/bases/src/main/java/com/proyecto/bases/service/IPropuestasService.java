package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.PropuestasModel;

public interface IPropuestasService {
    PropuestasModel crearPropuesta(PropuestasModel propuesta);
    List<PropuestasModel> listarPropuestas();
    PropuestasModel buscarPropuestaPorId(ObjectId id);
}
