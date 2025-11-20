package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.PropuestasModel;
import com.proyecto.bases.repository.IPropuestasRepository;

@Service
public class PropuestasServiceImp implements IPropuestasService {

    @Autowired
    private IPropuestasRepository propuestasRepository;

    @Override
    public PropuestasModel crearPropuesta(PropuestasModel propuesta) {
        return propuestasRepository.save(propuesta);
    }

    @Override
    public List<PropuestasModel> listarPropuestas() {
        return propuestasRepository.findAll();
    }

    @Override
    public PropuestasModel buscarPropuestaPorId(ObjectId id) {
        return propuestasRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Propuesta con id " + id + " no encontrada."));
    }
}
