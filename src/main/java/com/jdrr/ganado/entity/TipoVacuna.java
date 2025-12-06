package com.jdrr.ganado.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipo_vacuna")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoVacuna {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "nombre_vacuna", nullable = false)
    private String nombreVacuna;
}

