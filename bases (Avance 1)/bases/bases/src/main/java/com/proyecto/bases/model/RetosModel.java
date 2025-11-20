package com.proyecto.bases.model;

import java.time.LocalDate;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("retos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RetosModel {

    @Id
    private ObjectId id;

    private String titulo;
    private String descripcion;

    private LocalDate fechaInicio;         
    private LocalDate fechaFinalizacion;  

    private List<ObjectId> librosAsociados;  // libros

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
