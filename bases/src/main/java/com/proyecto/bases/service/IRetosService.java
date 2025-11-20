package com.proyecto.bases.service;

import java.util.List;
import org.bson.types.ObjectId;

import com.proyecto.bases.model.RetosModel;

public interface IRetosService {
    RetosModel crearReto(RetosModel reto);
    List<RetosModel> listarRetos();
    RetosModel buscarRetoPorId(ObjectId id);
}
