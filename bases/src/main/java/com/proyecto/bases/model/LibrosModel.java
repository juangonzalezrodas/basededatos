package com.proyecto.bases.model;

import java.time.LocalDate;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("libros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibrosModel {

    @Id
    private ObjectId id;

    private String titulo;
    private String autor;
    private String añoPublicacion;
    private String sinopsis;
    private byte[] portada;            
    private String estadoLectura;
    private String genero;
    private LocalDate fechaSeleccion;  

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}

