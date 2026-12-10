package com.example.synclist.modelOld;

import java.util.List;

public class Elemento {
    private static int cont = 0;
    private int id;
    private String nombre;
    private String descripcion;
    private List<Integer> imagenes;
    private String addBy;
    private boolean completado;
    private boolean fijado;
    private boolean estaExpandido;

    public Elemento(String nombre, String addBy) {
        this.nombre = nombre;
        this.addBy = addBy;
        this.id = cont+1;
        this.completado = false;
        this.fijado = false;
        this.estaExpandido = false;
    }

    public Elemento(String nombre, String descripcion, String addBy) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.addBy = addBy;
        cont++;
        this.id = cont;
        this.completado = false;
        this.fijado = false;
        this.estaExpandido = false;
    }

    public Elemento(String nombre, String descripcion, List<Integer> imagenes, String addBy) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenes = imagenes;
        this.addBy = addBy;
        this.id = cont+1;
        this.completado = false;
        this.fijado = false;
        this.estaExpandido = false;
    }

    public void addImagen(Integer imagen){
        imagenes.add(imagen);
    }

    public void eliminarImagen(Integer imagen){
        imagenes.remove(imagenes.indexOf(imagen));
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Integer> getImagenes() {
        return imagenes;
    }

    public void setImagenes(List<Integer> imagenes) {
        this.imagenes = imagenes;
    }

    public String getAddBy() {
        return addBy;
    }

    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }

    public boolean isFijado() {
        return fijado;
    }

    public void setFijado(boolean fijado) {
        this.fijado = fijado;
    }

    public boolean isEstaExpandido() {
        return estaExpandido;
    }

    public void setEstaExpandido(boolean estaExpandido) {
        this.estaExpandido = estaExpandido;
    }
}
