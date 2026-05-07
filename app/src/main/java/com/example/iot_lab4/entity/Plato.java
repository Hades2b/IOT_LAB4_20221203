package com.example.iot_lab4.entity;

import java.io.Serializable;

public class Plato implements Serializable {

    private int id;
    private String nombre;
    private String imagen;
    private String area;
    private String pais;


    public Plato(int id, String nombre, String imagen, String area, String pais) {
        this.id = id;
        this.nombre = nombre;
        this.imagen = imagen;
        this.area = area;
        this.pais = pais;
    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagen() {
        return imagen;
    }
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getArea() {
        return area;
    }
    public void setArea(String area) {
        this.area = area;
    }

    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
}
