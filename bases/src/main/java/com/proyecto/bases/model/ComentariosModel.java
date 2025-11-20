package com.proyecto.bases.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("comentarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComentariosModel {

    @Id
    private ObjectId id;

    private ObjectId usuarioId;     
    private ObjectId reseñaId;     
    private String comentario;

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
