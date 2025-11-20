package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.ForosModel;

public interface IForosService {
    ForosModel crearForo(ForosModel foro);
    List<ForosModel> listarForos();
    ForosModel buscarForoPorId(ObjectId id);
}
