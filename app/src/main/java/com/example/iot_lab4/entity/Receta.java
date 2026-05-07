package com.example.iot_lab4.entity;

import java.io.Serializable;

public class Receta implements Serializable {

    private int idPlato;
    private String nombrePlato;
    private String nombreCat;
    private String area;

    private String instrucciones;

    private String ingrediente1;
    private String ingrediente2;
    private String ingrediente3;


    public Receta(int idPlato, String nombrePlato, String nombreCat, String area, String instrucciones, String ingrediente1, String ingrediente2, String ingrediente3) {
        this.idPlato = idPlato;
        this.nombrePlato = nombrePlato;
        this.nombreCat = nombreCat;
        this.area = area;
        this.instrucciones = instrucciones;
        this.ingrediente1 = ingrediente1;
        this.ingrediente2 = ingrediente2;
        this.ingrediente3 = ingrediente3;
    }


    public int getIdPlato() {
        return idPlato;
    }

    public void setIdPlato(int idPlato) {
        this.idPlato = idPlato;
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public void setNombrePlato(String nombrePlato) {
        this.nombrePlato = nombrePlato;
    }

    public String getNombreCat() {
        return nombreCat;
    }

    public void setNombreCat(String nombreCat) {
        this.nombreCat = nombreCat;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(String instrucciones) {
        this.instrucciones = instrucciones;
    }

    public String getIngrediente1() {
        return ingrediente1;
    }

    public void setIngrediente1(String ingrediente1) {
        this.ingrediente1 = ingrediente1;
    }

    public String getIngrediente2() {
        return ingrediente2;
    }

    public void setIngrediente2(String ingrediente2) {
        this.ingrediente2 = ingrediente2;
    }

    public String getIngrediente3() {
        return ingrediente3;
    }

    public void setIngrediente3(String ingrediente3) {
        this.ingrediente3 = ingrediente3;
    }
}
