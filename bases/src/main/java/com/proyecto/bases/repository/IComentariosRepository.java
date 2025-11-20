package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.ComentariosModel;

public interface IComentariosRepository extends MongoRepository<ComentariosModel, ObjectId> {

}
