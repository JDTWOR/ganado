package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Potrero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PotreroRequest {
    private Integer tipoPastoId;
    private Integer responsableId;
    
    @NotNull(message = "El tenant es obligatorio")
    private Integer tenantId;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotNull(message = "La capacidad es obligatoria")
    private Integer capacidad;
    
    @NotNull(message = "Las hectáreas son obligatorias")
    private Float hectareas;
    
    @NotNull(message = "La ocupación es obligatoria")
    private Integer ocupacion;
    
    private String descripcion;
    
    @NotNull(message = "El estado es obligatorio")
    private Potrero.Estado estado;
}

