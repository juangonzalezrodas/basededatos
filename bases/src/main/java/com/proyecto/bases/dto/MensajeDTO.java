package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MensajeDTO {
    private String id;
    private String idForo;
    private String idUsuario;
    private String contenido;
    private String idMensPadre;
    private Integer nivel;
    private LocalDate fechaMens;
}