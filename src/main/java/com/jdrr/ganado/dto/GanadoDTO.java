package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Ganado;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GanadoDTO {
    private Integer id;
    private Integer potreroId;
    private Integer personaId;
    private Integer estadoId;
    private Integer tenantId;
    private String nombre;
    private Integer peso;
    private String raza;
    private LocalDateTime fechaNacimiento;
    private Ganado.Sexo sexo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}

