package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.LibrosModel;

public interface ILibrosService {
    LibrosModel crearLibro(LibrosModel libro);
    List<LibrosModel> listarLibros();
    LibrosModel buscarLibroPorId(ObjectId id);
}
