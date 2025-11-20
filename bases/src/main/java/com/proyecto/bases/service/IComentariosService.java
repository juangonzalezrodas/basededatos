package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.ComentariosModel;

public interface IComentariosService {
    ComentariosModel crearComentario(ComentariosModel comentario);
    List<ComentariosModel> listarComentarios();
    ComentariosModel buscarComentarioPorId(ObjectId id);
}
