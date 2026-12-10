package com.example.synclist.modelOld;

import java.util.ArrayList;
import java.util.List;

public class Lista {
    private static int cont = 0;
    private int id;
    private String titulo;
    private Tipo tipo;
    private List<Elemento> elementos;
    private boolean favorita;
    private boolean completado;

    public Lista(String titulo, Tipo tipo) {
        this.titulo = titulo;
        this.tipo = tipo;
        cont++;
        this.id = cont;
        this.elementos = new ArrayList<>();
        this.favorita = false;
        this.completado = false;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public List<Elemento> getElementos() {
        return elementos;
    }

    public void setElementos(List<Elemento> elementos) {
        this.elementos = elementos;
    }

    public boolean isFavorita() {
        return favorita;
    }

    public void setFavorita(boolean favorita) {
        this.favorita = favorita;
    }

    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }
}
