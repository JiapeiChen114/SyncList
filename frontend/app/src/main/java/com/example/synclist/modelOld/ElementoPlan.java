package com.example.synclist.modelOld;

import java.util.List;

public class ElementoPlan extends Elemento{
    private double precio;

    public ElementoPlan(String nombre, String addBy) {
        super(nombre, addBy);
    }

    public ElementoPlan(String nombre, String descripcion, String addBy) {
        super(nombre, descripcion, addBy);
    }

    public ElementoPlan(String nombre, String descripcion, List<Integer> imagenes, String addBy) {
        super(nombre, descripcion, imagenes, addBy);
    }

    public ElementoPlan(String nombre, String addBy, double precio) {
        super(nombre, addBy);
        this.precio = precio;
    }

    public ElementoPlan(String nombre, String descripcion, String addBy, double precio) {
        super(nombre, descripcion, addBy);
        this.precio = precio;
    }

    public ElementoPlan(String nombre, String descripcion, List<Integer> imagenes, String addBy, double precio) {
        super(nombre, descripcion, imagenes, addBy);
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
