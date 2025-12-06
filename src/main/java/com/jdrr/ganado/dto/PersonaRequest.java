package com.jdrr.ganado.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonaRequest {
    private Integer rolId;
    
    @NotNull(message = "El tenant es obligatorio")
    private Integer tenantId;
    
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    
    @Email(message = "El email debe tener un formato válido")
    private String email;
    
    private String telefono;
}

