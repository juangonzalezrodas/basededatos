package com.proyecto.bases.model;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("reseñas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReseñasModel {

    @Id
    private ObjectId id;

    private Integer calificacion;            
    private String opinionEscrita;

    private ObjectId libroId;               
    private ObjectId usuarioId;              

    private List<ArchivoAdjunto> archivosAdjuntos;
    private List<ObjectId> votosUtiles;      

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
