package com.example.synclist.modelOld;

import com.example.synclist.R;

import java.util.ArrayList;
import java.util.List;

public class DatosPrueba {
    public static List<Usuario> usuarios = new ArrayList<>();

    public static void inicializarDatos(){
        usuarios.add(new Usuario("admin@example.com", "admin", "admin"));
        List<Lista> listas = new ArrayList<>();
        listas.add(new ListaBasica("Vuelta al cole"));
        listas.add(new ListaPlanes("Viaje a Londres"));
        listas.get(1).setFavorita(true);
        listas.get(0).setFavorita(true);

        listas.add(new ListaBasica("Lista de deseos"));
        listas.add(new ListaPlanes("Propósitos de Año Nuevo"));
        listas.add(new ListaBasica("Lecturas pendientes"));
        listas.add(new ListaBasica("Series pendientes"));
        listas.get(3).setFavorita(true);

        List<Elemento> elementosB = new ArrayList<>();
        List<Integer> imagenes = new ArrayList<>();
        imagenes.add(R.drawable.img);
        elementosB.add(new Elemento("Lápices de colores", "Caja de 12 colores", imagenes,"admin"));
        listas.get(0).setElementos(elementosB);

        List<Elemento> elementosP = new ArrayList<>();
        elementosP.add(new ElementoPlan("Hotel", "admin", 313.34));
        elementosP.add(new ElementoPlan("Reservar bote", "Reservar un bote en el río Seghif", "admin", 45));
        listas.get(1).setElementos(elementosP);

        usuarios.get(0).setListas(listas);
    }
}
