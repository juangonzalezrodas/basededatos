package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.ComentariosModel;
import com.proyecto.bases.repository.IComentariosRepository;

@Service
public class ComentariosServiceImp implements IComentariosService {

    @Autowired
    private IComentariosRepository comentariosRepository;

    @Override
    public ComentariosModel crearComentario(ComentariosModel comentario) {
        return comentariosRepository.save(comentario);
    }

    @Override
    public List<ComentariosModel> listarComentarios() {
        return comentariosRepository.findAll();
    }

    @Override
    public ComentariosModel buscarComentarioPorId(ObjectId id) {
        return comentariosRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Comentario con id " + id + " no encontrado."));
    }
}
