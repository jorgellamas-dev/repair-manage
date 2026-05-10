package com.repairmanage.domain.entity;

import com.repairmanage.domain.enums.EstadoReparacion;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reparacion")
public class Reparacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reparacion_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_id", nullable = false)
    private Equipo equipo;

    @Column(name = "problema_declarado", nullable = false, length = 1000)
    private String problemaDeclarado;

    @Column(name = "diagnostico", length = 1000)
    private String diagnostico;

    @Column(name = "observaciones_internas", length = 1000)
    private String observacionesInternas;

    @Column(name = "presupuesto", precision = 15, scale = 2)
    private BigDecimal presupuesto;

    @Column(name = "senia", precision = 15, scale = 2)
    private BigDecimal senia;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 50)
    private EstadoReparacion estado = EstadoReparacion.RECIBIDO;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDateTime fechaIngreso = LocalDateTime.now();

    @Column(name = "fecha_estimada_entrega")
    private LocalDateTime fechaEstimadaEntrega;

    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega;

    @Column(name = "facturada", nullable = false)
    private Boolean facturada = false;

    public Long getId() { return id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    public String getProblemaDeclarado() { return problemaDeclarado; }
    public void setProblemaDeclarado(String problemaDeclarado) { this.problemaDeclarado = problemaDeclarado; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getObservacionesInternas() { return observacionesInternas; }
    public void setObservacionesInternas(String observacionesInternas) { this.observacionesInternas = observacionesInternas; }

    public BigDecimal getPresupuesto() { return presupuesto; }
    public void setPresupuesto(BigDecimal presupuesto) { this.presupuesto = presupuesto; }

    public BigDecimal getSenia() { return senia; }
    public void setSenia(BigDecimal senia) { this.senia = senia; }

    public EstadoReparacion getEstado() { return estado; }
    public void setEstado(EstadoReparacion estado) { this.estado = estado; }

    public LocalDateTime getFechaIngreso() { return fechaIngreso; }

    public Boolean getFacturada() { return facturada; }
    public void setFacturada(Boolean facturada) { this.facturada = facturada; }
}