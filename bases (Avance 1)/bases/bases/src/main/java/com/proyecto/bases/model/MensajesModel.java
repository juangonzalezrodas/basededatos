package com.proyecto.bases.model;

import java.time.LocalDate;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("mensajes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MensajesModel {

    @Id
    private ObjectId id;

    private ObjectId idForo;        // foros
    private ObjectId idUsuario;     // usuarios

    private String contenido;
    private ObjectId idMensPadre;   // mensajes

    private Integer nivel;          
    private LocalDate fechaMens;    

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}

