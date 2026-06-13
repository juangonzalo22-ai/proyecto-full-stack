package com.example.Spendy.modelos;

import com.example.Spendy.modelos.utils.TipoComercio;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "comercios")
public class Comercio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nit", nullable = false, unique = true, length = 15)
    private String nit;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "actividad", nullable = false, length = 50)
    private String actividad;

    @Column(name = "correo", nullable = false, unique = true, length = 100)
    private String correo;

    @Column(name = "telefono", nullable = false, unique = true, length = 20)
    private String telefono;

    @Column(name = "tipo_comercio", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoComercio tipoComercio;

    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;

    @Column(name = "url", length = 200)
    private String url;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    // CORRECCIÓN: constructor vacío requerido por JPA
    public Comercio() {}

    // CORRECCIÓN: se eliminó la relación ManyToOne con Gasto porque causaba
    // un ciclo de dependencia circular: Gasto → Comercio → Gasto.
    // Los comercios existen de forma independiente; el Gasto referencia al Comercio, no al revés.

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getActividad() { return actividad; }
    public void setActividad(String actividad) { this.actividad = actividad; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public TipoComercio getTipoComercio() { return tipoComercio; }
    public void setTipoComercio(TipoComercio tipoComercio) { this.tipoComercio = tipoComercio; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
