package com.example.synclist.modelOld;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String email;
    private String nombre;
    private String contra;
    private List<Lista> listas;

    public Usuario(String email, String nombre, String contra) {
        this.email = email;
        this.nombre = nombre;
        this.contra = contra;
        this.listas = new ArrayList<>();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public List<Lista> getListas() {
        return listas;
    }

    public void setListas(List<Lista> listas) {
        this.listas = listas;
    }
}
