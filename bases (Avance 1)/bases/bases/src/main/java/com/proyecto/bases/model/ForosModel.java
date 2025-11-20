package com.proyecto.bases.model;

import java.time.LocalDate;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("foros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForosModel {

    @Id
    private ObjectId id;

    private ObjectId creadorId;     
    private String titulo;
    private String descripcion;
    private LocalDate fechaCreacion; 
    private Boolean estaActivo;      

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
