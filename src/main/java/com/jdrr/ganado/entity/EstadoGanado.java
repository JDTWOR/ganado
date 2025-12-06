package com.jdrr.ganado.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estado_ganado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoGanado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "tipo_estado", nullable = false)
    private String tipoEstado;
}

