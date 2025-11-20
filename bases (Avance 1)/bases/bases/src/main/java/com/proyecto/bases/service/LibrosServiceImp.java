package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.LibrosModel;
import com.proyecto.bases.repository.ILibrosRepository;

@Service
public class LibrosServiceImp implements ILibrosService {

    @Autowired
    private ILibrosRepository librosRepository;

    @Override
    public LibrosModel crearLibro(LibrosModel libro) {
        return librosRepository.save(libro);
    }

    @Override
    public List<LibrosModel> listarLibros() {
        return librosRepository.findAll();
    }

    @Override
    public LibrosModel buscarLibroPorId(ObjectId id) {
        return librosRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Libro con id " + id + " no encontrado."));
    }
}
