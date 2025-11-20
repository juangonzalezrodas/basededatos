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

@Document("reuniones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReunionesModel {

    @Id
    private ObjectId id;

    private LocalDate fechaHora;
    private String modalidad;
    private String lugarEnlace;

    private List<ObjectId> listaAsistentes;        // usuarios
    private List<ArchivoAdjunto> archivosAdjuntos; // embebidos
    private ObjectId libroDiscutido;               // libro

    @JsonProperty("id")
    public String getIdAsString() {
        return id != null ? id.toHexString() : null;
    }
}
