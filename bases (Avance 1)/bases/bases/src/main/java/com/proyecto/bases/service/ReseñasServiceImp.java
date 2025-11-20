package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.ReseñasModel;
import com.proyecto.bases.repository.IReseñasRepository;

@Service
public class ReseñasServiceImp implements IReseñasService {

    @Autowired
    private IReseñasRepository reseñasRepository;

    @Override
    public ReseñasModel crearReseña(ReseñasModel reseña) {
        return reseñasRepository.save(reseña);
    }

    @Override
    public List<ReseñasModel> listarReseñas() {
        return reseñasRepository.findAll();
    }

    @Override
    public ReseñasModel buscarReseñaPorId(ObjectId id) {
        return reseñasRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Reseña con id " + id + " no encontrada."));
    }
}
