package com.example.Spendy.modelos;

import com.example.Spendy.modelos.utils.Estado;
import com.example.Spendy.modelos.utils.Prioridad;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "responsable", nullable = false, length = 50)
    private String responsable;

    @Column(name = "edad", nullable = false)
    private Integer edad;

    @Column(name = "justificacion", length = 500)
    private String justificacion;

    // CORRECCIÓN: había dos campos mapeados a "presupuesto_asignado" (presupuestoAsignado y montoGastado).
    // Se asignaron nombres de columna distintos para cada uno.
    @Column(name = "presupuesto_asignado", nullable = false)
    private Double presupuestoAsignado;

    @Column(name = "monto_gastado")
    private Double montoGastado;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Column(name = "prioridad", nullable = false)
    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;

    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "fk_gasto", referencedColumnName = "id")
    private Gasto gasto;

    // CORRECCIÓN: constructor vacío requerido por JPA
    public Categoria() {}

    public Categoria(Integer id, String nombre, LocalDate fechaCreacion, String responsable,
                     Integer edad, String justificacion, Double presupuestoAsignado,
                     Double montoGastado, Estado estado, Prioridad prioridad, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.responsable = responsable;
        this.edad = edad;
        this.justificacion = justificacion;
        this.presupuestoAsignado = presupuestoAsignado;
        this.montoGastado = montoGastado;
        this.estado = estado;
        this.prioridad = prioridad;
        this.tipo = tipo;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getJustificacion() { return justificacion; }
    public void setJustificacion(String justificacion) { this.justificacion = justificacion; }

    public Double getPresupuestoAsignado() { return presupuestoAsignado; }
    public void setPresupuestoAsignado(Double presupuestoAsignado) { this.presupuestoAsignado = presupuestoAsignado; }

    public Double getMontoGastado() { return montoGastado; }
    public void setMontoGastado(Double montoGastado) { this.montoGastado = montoGastado; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public Prioridad getPrioridad() { return prioridad; }
    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Gasto getGasto() { return gasto; }
    public void setGasto(Gasto gasto) { this.gasto = gasto; }
}
