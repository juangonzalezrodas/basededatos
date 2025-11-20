package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.ReseñasModel;

public interface IReseñasService {
    ReseñasModel crearReseña(ReseñasModel reseña);
    List<ReseñasModel> listarReseñas();
    ReseñasModel buscarReseñaPorId(ObjectId id);
}
