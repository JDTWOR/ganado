package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Vacunacion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VacunacionDTO {
    private Integer id;
    private Integer animalId;
    private Integer tipoVacunaId;
    private Integer responsableId;
    private Integer tenantId;
    private String nombreAnimal;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private LocalDateTime fechaAplicacion;
    private LocalDateTime proximaDosis;
    private Vacunacion.Estado estado;
}

