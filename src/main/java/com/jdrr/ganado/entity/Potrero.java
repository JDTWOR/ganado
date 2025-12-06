package com.jdrr.ganado.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "potrero")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Potrero {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_pasto")
    private TipoPasto tipoPasto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_persona_id")
    private Persona responsable;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private Integer capacidad;
    
    @Column(nullable = false)
    private Float hectareas;
    
    @Column(nullable = false)
    private Integer ocupacion;
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado;
    
    @OneToMany(mappedBy = "potrero", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistorialPotrero> historiales;
    
    @OneToMany(mappedBy = "potrero", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ganado> ganados;
    
    public enum Estado {
        ACTIVO, INACTIVO, MANTENIMIENTO
    }
}

