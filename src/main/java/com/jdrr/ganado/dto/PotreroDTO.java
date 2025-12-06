package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Potrero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PotreroDTO {
    private Integer id;
    private Integer tipoPastoId;
    private Integer responsableId;
    private Integer tenantId;
    private String nombre;
    private Integer capacidad;
    private Float hectareas;
    private Integer ocupacion;
    private String descripcion;
    private Potrero.Estado estado;
}

