package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.ReseñasModel;

public interface IReseñasRepository extends MongoRepository<ReseñasModel, ObjectId> {

}
