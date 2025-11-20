package com.proyecto.bases.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.proyecto.bases.model.MensajesModel;

public interface IMensajesRepository extends MongoRepository<MensajesModel, ObjectId> {

}
