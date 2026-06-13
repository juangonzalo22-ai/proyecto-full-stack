package com.example.Spendy.modelos;

import com.example.Spendy.modelos.utils.Genero;
import com.example.Spendy.modelos.utils.TipoDocumento;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombres", nullable = false, length = 50)
    private String nombres;

    @Column(name = "tipo_documento", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoDocumento tipoDocumento;

    @Column(name = "documento", nullable = false, unique = true, length = 15)
    private String documento;

    @Column(name = "edad", nullable = false)
    private Integer edad;

    @Column(name = "correo", nullable = false, unique = true, length = 100)
    private String correo;

    @Column(name = "telefono", nullable = false, unique = true, length = 20)
    private String telefono;

    @Column(name = "salario", nullable = false)
    private Double salario;

    @Column(name = "genero", nullable = false)
    @Enumerated(EnumType.STRING)
    private Genero genero;

    // CORRECCIÓN: "contraseña" con ñ causaba errores de encoding en algunos sistemas.
    // Renombrado a "contrasena" en la columna, pero el getter/setter mantiene el nombre Java.
    @Column(name = "contrasena", nullable = false, length = 50)
    private String contrasena;

    // CORRECCIÓN: se agregó constructor vacío requerido por JPA/Hibernate
    public Usuario() {}

    // CORRECCIÓN: se eliminaron gastos y metodoPagos del constructor para evitar
    // referencias circulares en la serialización JSON
    public Usuario(Integer id, String nombres, TipoDocumento tipoDocumento, String documento,
                   Integer edad, String correo, String telefono, Double salario,
                   Genero genero, String contrasena) {
        this.id = id;
        this.nombres = nombres;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.edad = edad;
        this.correo = correo;
        this.telefono = telefono;
        this.salario = salario;
        this.genero = genero;
        this.contrasena = contrasena;
    }

    // Relaciones - @JsonIgnore para evitar bucles infinitos de serialización
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Gasto> gastos;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<MetodoPago> metodoPagos;

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }

    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    // Alias para compatibilidad con el frontend que envía "contraseña"
    public String getContraseña() { return contrasena; }
    public void setContraseña(String contrasena) { this.contrasena = contrasena; }

    public List<Gasto> getGastos() { return gastos; }
    public void setGastos(List<Gasto> gastos) { this.gastos = gastos; }

    public List<MetodoPago> getMetodoPagos() { return metodoPagos; }
    public void setMetodoPagos(List<MetodoPago> metodoPagos) { this.metodoPagos = metodoPagos; }
}
