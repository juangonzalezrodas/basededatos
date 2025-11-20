package com.proyecto.bases.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.proyecto.bases.model.MensajesModel;

public interface IMensajesService {
    MensajesModel crearMensaje(MensajesModel mensaje);
    List<MensajesModel> listarMensajes();
    MensajesModel buscarMensajePorId(ObjectId id);
}
