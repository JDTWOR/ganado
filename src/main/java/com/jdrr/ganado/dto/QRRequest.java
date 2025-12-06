package com.jdrr.ganado.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QRRequest {
    private Integer ganadoId;
    private Integer personaEncargadoId;
    private Integer personaDuenoId;
    
    @NotNull(message = "El tenant es obligatorio")
    private Integer tenantId;
    
    @NotBlank(message = "El código QR es obligatorio")
    private String codigoQr;
}

