package com.proyecto.bases.model;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("propuestas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropuestasModel {

    @Id
    private ObjectId id;

    private ObjectId usuarioId;       

    private String titulo;
    private String autor;
    private String descripcion;
    private String estado;          

    private List<ObjectId> votos;   

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
