package com.jdrr.ganado.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QRDTO {
    private Integer id;
    private Integer ganadoId;
    private Integer personaEncargadoId;
    private Integer personaDuenoId;
    private Integer tenantId;
    private String codigoQr;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}

