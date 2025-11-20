package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.InscripcionesModel;
import com.proyecto.bases.repository.IInscripcionesRepository;

@Service
public class InscripcionesServiceImp implements IInscripcionesService {

    @Autowired
    private IInscripcionesRepository inscripcionesRepository;

    @Override
    public InscripcionesModel crearInscripcion(InscripcionesModel inscripcion) {
        return inscripcionesRepository.save(inscripcion);
    }

    @Override
    public List<InscripcionesModel> listarInscripciones() {
        return inscripcionesRepository.findAll();
    }

    @Override
    public InscripcionesModel buscarInscripcionPorId(ObjectId id) {
        return inscripcionesRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Inscripción con id " + id + " no encontrada."));
    }
}
