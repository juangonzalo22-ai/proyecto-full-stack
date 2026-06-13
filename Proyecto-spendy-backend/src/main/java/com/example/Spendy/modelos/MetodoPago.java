package com.example.Spendy.modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "metodos_pago")
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "franquicia", length = 50)
    private String franquicia;

    @Column(name = "estado", nullable = false)
    private boolean estado;

    @Column(name = "descripcion", length = 300)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id")
    private Usuario usuario;

    // CORRECCIÓN: constructor vacío requerido por JPA
    public MetodoPago() {}

    public MetodoPago(Integer id, String nombre, String franquicia, boolean estado,
                      String descripcion, Usuario usuario) {
        this.id = id;
        this.nombre = nombre;
        this.franquicia = franquicia;
        this.estado = estado;
        this.descripcion = descripcion;
        this.usuario = usuario;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getFranquicia() { return franquicia; }
    public void setFranquicia(String franquicia) { this.franquicia = franquicia; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
