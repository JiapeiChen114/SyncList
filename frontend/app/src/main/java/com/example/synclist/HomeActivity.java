package com.example.synclist;

import static com.example.synclist.modelOld.DatosPrueba.usuarios;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.synclist.modelOld.Elemento;
import com.example.synclist.modelOld.Lista;
import com.example.synclist.modelOld.ListaPlanes;
import com.example.synclist.modelOld.Usuario;
import com.google.android.material.card.MaterialCardView;

import java.util.List;
import java.util.stream.Collectors;

public class HomeActivity extends AppCompatActivity {
    private Lista listaActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

//        Bundle extras = getIntent().getExtras();
//        int idUsuario = extras.getInt("idUsuario");
//        Usuario usuario = usuarios.get(idUsuario);
//
//        final TextView saludo = findViewById(R.id.tvSaludo);
//        String saludar = "¡Hola " + usuario.getNombre() + "!";
//        saludo.setText(saludar);
//
//        final TextView listasActivas = findViewById(R.id.tvActivos);
//        int activos = Math.toIntExact(usuario.getListas().stream().filter(lista -> !lista.isCompletado()).count());
//        String texActivos = "Tienes " + activos + " listas activas";
//        listasActivas.setText(texActivos);

        //Pintamos las listas en Favoritas
        final LinearLayout lyFavoritas = findViewById(R.id.lyFavoritas);
        final TextView sinFav = findViewById(R.id.tvDescFav);

//        List<Lista> listas = usuario.getListas();
//        List<Lista> listasFavoritas = listas.stream().filter(Lista::isFavorita).collect(Collectors.toList());
//
//        if(listasFavoritas.isEmpty()){
//            sinFav.setVisibility(TextView.VISIBLE);
//        }else{
//            sinFav.setVisibility(TextView.GONE);
//
//            for (Lista lista : listasFavoritas){
//                listaActual = lista;
//                MaterialCardView card = getCard(R.layout.card_fav, lyFavoritas, listaActual, idUsuario);
//                lyFavoritas.addView(card);
//            }
//        }

        //Pintamos en Listas
        final LinearLayout lyListas = findViewById(R.id.lyListas);
        final TextView sinListas = findViewById(R.id.tvDescList);

//        if(listas.isEmpty()){
//            sinListas.setVisibility(View.VISIBLE);
//        }else{
//            sinListas.setVisibility(View.GONE);
//
//            for (Lista lista : listas){
//                MaterialCardView card = getCard(R.layout.card_lists, lyListas, lista, idUsuario);
//                lyListas.addView(card);
//            }
//        }


        //Futuras implementaciones
        final TextView verFavs = findViewById(R.id.tvMasF);

        verFavs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });

        final TextView verListas = findViewById(R.id.tvMasR);

        verListas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });

        final ImageButton verPerfil = findViewById(R.id.ibPerfil);

        verPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });

        final ImageButton verNotis = findViewById(R.id.ibNoti);

        verNotis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });

        final Button btnCrear = findViewById(R.id.btnCrearLista);

        btnCrear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @NonNull
    private MaterialCardView getCard(int plantilla, LinearLayout contenedor, Lista lista, int idUsuario) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View vista = inflater.inflate(plantilla, contenedor, false);

        MaterialCardView card = vista.findViewById(R.id.card);
        final ImageButton mas = vista.findViewById(R.id.ibMas);
        final ImageView icono = vista.findViewById(R.id.ivIcLista);
        final TextView titulo = vista.findViewById(R.id.tvNombreLista);
        final TextView tipo = vista.findViewById(R.id.tvDetalles);

        titulo.setText(lista.getTitulo());

        if (lista instanceof ListaPlanes) {
            card.setStrokeColor(getResources().getColor(R.color.fondoIcPlanes));
            card.setCardBackgroundColor(getResources().getColor(R.color.fondoTPlanes));
            icono.setImageResource(R.drawable.ic_calendar);
            icono.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.fondoIcPlanes)));

            if(tipo!=null){
                tipo.setText("Planes");
            }
        }

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intentC = new Intent(HomeActivity.this, ListActivity.class);
//                intentC.putExtra("idLista", lista.getId());
//                intentC.putExtra("idUsuario", idUsuario);
//                startActivity(intentC);
            }
        });

        mas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(HomeActivity.this, v);
                popup.getMenuInflater().inflate(R.menu.menu_context_listas, popup.getMenu());
                configVisibilidadFav(popup.getMenu(), lista);

                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        return onContextItemSelected(item);
                    }
                });

                popup.show();
            }
        });

        card.setTag(lista);
        registerForContextMenu(card);
        return card;
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_context_listas, menu);

        if(v.getTag() instanceof Lista){
            Lista listaSelect = (Lista) v.getTag();
            configVisibilidadFav(menu, listaSelect);
        }
    }

    private static void configVisibilidadFav(Menu menu, Lista listaSelect) {
        MenuItem quitarFav = menu.findItem(R.id.moQuitarFav);
        MenuItem marcarFav = menu.findItem(R.id.moMarcarFav);

        if(listaSelect.isFavorita()){
            quitarFav.setVisible(true);
            marcarFav.setVisible(false);
        }else{
            quitarFav.setVisible(false);
            marcarFav.setVisible(true);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int opcion = item.getItemId();

        if(opcion == R.id.moCompartir || opcion == R.id.moQuitarFav || opcion == R.id.moMarcarFav || opcion == R.id.moEliminar){
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
        } else if (opcion == R.id.moEnviar) {
            Intent intentEnv = new Intent(Intent.ACTION_SENDTO);
            intentEnv.setData(Uri.parse("mailto:"));
            intentEnv.putExtra(Intent.EXTRA_SUBJECT, "Lista: " + listaActual.getTitulo());

            String elementos = listaActual.getElementos().stream().map(Elemento::getNombre).collect(Collectors.joining("\n- ", "- ", ""));
            intentEnv.putExtra(Intent.EXTRA_TEXT, elementos);
            startActivity(Intent.createChooser(intentEnv, "Enviar lista por correo"));
        }
        return true;
    }


}