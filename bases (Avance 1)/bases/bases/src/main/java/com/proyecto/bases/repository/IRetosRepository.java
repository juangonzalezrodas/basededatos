package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.RetosModel;

public interface IRetosRepository extends MongoRepository<RetosModel, ObjectId> {

}
