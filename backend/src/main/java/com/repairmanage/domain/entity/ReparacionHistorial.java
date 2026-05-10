package com.repairmanage.domain.entity;

import com.repairmanage.domain.enums.EstadoReparacion;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reparacion_historial")
public class ReparacionHistorial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reparacion_historial_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reparacion_id", nullable = false)
    private Reparacion reparacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_anterior", length = 50)
    private EstadoReparacion estadoAnterior;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_nuevo", nullable = false, length = 50)
    private EstadoReparacion estadoNuevo;

    @Column(name = "observacion", length = 500)
    private String observacion;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    public Long getId() { return id; }

    public Reparacion getReparacion() { return reparacion; }
    public void setReparacion(Reparacion reparacion) { this.reparacion = reparacion; }

    public EstadoReparacion getEstadoAnterior() { return estadoAnterior; }
    public void setEstadoAnterior(EstadoReparacion estadoAnterior) { this.estadoAnterior = estadoAnterior; }

    public EstadoReparacion getEstadoNuevo() { return estadoNuevo; }
    public void setEstadoNuevo(EstadoReparacion estadoNuevo) { this.estadoNuevo = estadoNuevo; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public LocalDateTime getFecha() { return fecha; }
}