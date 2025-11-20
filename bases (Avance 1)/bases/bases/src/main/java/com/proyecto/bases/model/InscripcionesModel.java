package com.proyecto.bases.model;

import java.time.LocalDate;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("inscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionesModel {

    @Id
    private ObjectId id;

    private ObjectId usuarioId;        
    private ObjectId retoId;           

    private Double progreso;           
    private LocalDate fechaInscripcion; 

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
