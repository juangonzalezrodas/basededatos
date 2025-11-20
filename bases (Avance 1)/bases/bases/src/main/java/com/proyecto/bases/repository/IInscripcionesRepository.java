package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.InscripcionesModel;

public interface IInscripcionesRepository extends MongoRepository<InscripcionesModel, ObjectId> {

}
