package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Tenant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenantDTO {
    private Integer id;
    private String nombre;
    private String codigoTenant;
    private Tenant.Estado estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}

