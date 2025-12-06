package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Vacunacion;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VacunacionRequest {
    private Integer animalId;
    private Integer tipoVacunaId;
    private Integer responsableId;
    
    @NotNull(message = "El tenant es obligatorio")
    private Integer tenantId;
    
    private String nombreAnimal;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private LocalDateTime fechaAplicacion;
    private LocalDateTime proximaDosis;
    
    @NotNull(message = "El estado es obligatorio")
    private Vacunacion.Estado estado;
}

