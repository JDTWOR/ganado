package com.jdrr.ganado.dto;

import com.jdrr.ganado.entity.Tenant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenantRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotBlank(message = "El código tenant es obligatorio")
    private String codigoTenant;
    
    @NotNull(message = "El estado es obligatorio")
    private Tenant.Estado estado;
}

