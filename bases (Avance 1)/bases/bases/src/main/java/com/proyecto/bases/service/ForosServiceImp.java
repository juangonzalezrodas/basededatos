package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.ForosModel;
import com.proyecto.bases.repository.IForosRepository;

@Service
public class ForosServiceImp implements IForosService {

    @Autowired
    private IForosRepository forosRepository;

    @Override
    public ForosModel crearForo(ForosModel foro) {
        return forosRepository.save(foro);
    }

    @Override
    public List<ForosModel> listarForos() {
        return forosRepository.findAll();
    }

    @Override
    public ForosModel buscarForoPorId(ObjectId id) {
        return forosRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Foro con id " + id + " no encontrado."));
    }
}
