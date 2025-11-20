package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.LibrosModel;

public interface ILibrosRepository extends MongoRepository<LibrosModel, ObjectId> {

}
