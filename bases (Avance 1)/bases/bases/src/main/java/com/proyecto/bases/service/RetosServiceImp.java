package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.RetosModel;
import com.proyecto.bases.repository.IRetosRepository;

@Service
public class RetosServiceImp implements IRetosService {

    @Autowired
    private IRetosRepository retosRepository;

    @Override
    public RetosModel crearReto(RetosModel reto) {
        return retosRepository.save(reto);
    }

    @Override
    public List<RetosModel> listarRetos() {
        return retosRepository.findAll();
    }

    @Override
    public RetosModel buscarRetoPorId(ObjectId id) {
        return retosRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Reto con id " + id + " no encontrado."));
    }
}
