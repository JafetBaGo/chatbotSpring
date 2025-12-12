package com.example.georgiechat.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user")
public class ClienteSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "full_name")
    private String nombreCompleto;

    @Column(name = "email")
    private String correo;

    @Column(name = "phone_number")
    private String telefono;

    @Column(name = "address")
    private String direccion;


    @Column(name = "product_name")
    private String productoNombre;

    @Column(name = "product_brand")
    private String productoMarca;

    @Column(name = "presentation")
    private String presentacion;

    @Column(name = "quantity")
    private String cantidad;


    @Column(name = "register_date")
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    public ClienteSolicitud() {
    }

    public ClienteSolicitud(long id, String nombreCompleto, String correo, String telefono, String direccion, String productoNombre, String productoMarca, String presentacion, String cantidad, LocalDateTime fechaRegistro) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.productoNombre = productoNombre;
        this.productoMarca = productoMarca;
        this.presentacion = presentacion;
        this.cantidad = cantidad;
        this.fechaRegistro = fechaRegistro;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public void setProductoNombre(String productoNombre) {
        this.productoNombre = productoNombre;
    }

    public String getProductoMarca() {
        return productoMarca;
    }

    public void setProductoMarca(String productoMarca) {
        this.productoMarca = productoMarca;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
