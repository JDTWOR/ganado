package com.jdrr.ganado.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "vacunacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vacunacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_animal")
    private Ganado animal;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_vacuna")
    private TipoVacuna tipoVacuna;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable")
    private Persona responsable;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;
    
    @Column(name = "nombre_animal")
    private String nombreAnimal;
    
    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;
    
    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;
    
    @Column(name = "fecha_aplicacion")
    private LocalDateTime fechaAplicacion;
    
    @Column(name = "proxima_dosis")
    private LocalDateTime proximaDosis;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado;
    
    public enum Estado {
        PENDIENTE, APLICADA, COMPLETADA, CANCELADA
    }
}

