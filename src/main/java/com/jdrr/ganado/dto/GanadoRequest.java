package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Ganado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GanadoRequest {
    private Integer potreroId;
    private Integer personaId;
    private Integer estadoId;
    
    @NotNull(message = "El tenant es obligatorio")
    private Integer tenantId;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotNull(message = "El peso es obligatorio")
    private Integer peso;
    
    @NotBlank(message = "La raza es obligatoria")
    private String raza;
    
    private LocalDateTime fechaNacimiento;
    
    @NotNull(message = "El sexo es obligatorio")
    private Ganado.Sexo sexo;
}

