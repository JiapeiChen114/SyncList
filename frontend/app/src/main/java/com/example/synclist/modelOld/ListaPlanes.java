package com.example.synclist.modelOld;

public class ListaPlanes extends Lista{
    private double presupuestoDisponible;

    public ListaPlanes(String titulo) {
        super(titulo, Tipo.PLANES);
    }

    public double getPresupuestoDisponible() {
        return presupuestoDisponible;
    }

    public void setPresupuestoDisponible(double presupuestoDisponible) {
        this.presupuestoDisponible = presupuestoDisponible;
    }

    public double getTotalPrevisto(){
        return getElementos().stream().mapToDouble(e -> ((ElementoPlan) e).getPrecio()).sum();
    }
}
