package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.ReunionesModel;
import com.proyecto.bases.repository.IReunionesRepository;

@Service
public class ReunionesServiceImp implements IReunionesService {

    @Autowired
    private IReunionesRepository reunionesRepository;

    @Override
    public ReunionesModel crearReunion(ReunionesModel reunion) {
        return reunionesRepository.save(reunion);
    }

    @Override
    public List<ReunionesModel> listarReuniones() {
        return reunionesRepository.findAll();
    }

    @Override
    public ReunionesModel buscarReunionPorId(ObjectId id) {
        return reunionesRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Reunión con id " + id + " no encontrada."));
    }
}
