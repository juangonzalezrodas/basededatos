package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.bases.exception.RecursoNoEncontradoException;
import com.proyecto.bases.model.MensajesModel;
import com.proyecto.bases.repository.IMensajesRepository;

@Service
public class MensajesServiceImp implements IMensajesService {

    @Autowired
    private IMensajesRepository mensajesRepository;

    @Override
    public MensajesModel crearMensaje(MensajesModel mensaje) {
        return mensajesRepository.save(mensaje);
    }

    @Override
    public List<MensajesModel> listarMensajes() {
        return mensajesRepository.findAll();
    }

    @Override
    public MensajesModel buscarMensajePorId(ObjectId id) {
        return mensajesRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Mensaje con id " + id + " no encontrado."));
    }
}
