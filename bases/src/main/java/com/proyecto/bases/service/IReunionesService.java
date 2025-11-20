package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.ReunionesModel;

public interface IReunionesService {
    ReunionesModel crearReunion(ReunionesModel reunion);
    List<ReunionesModel> listarReuniones();
    ReunionesModel buscarReunionPorId(ObjectId id);
}
