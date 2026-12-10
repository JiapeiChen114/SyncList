package com.example.synclist;

import static com.example.synclist.modelOld.DatosPrueba.usuarios;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.synclist.modelOld.Elemento;
import com.example.synclist.modelOld.Lista;
import com.example.synclist.modelOld.Usuario;

import java.util.stream.Collectors;

public class ListActivity extends AppCompatActivity {
    private Lista listaActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle extras = getIntent().getExtras();
        int idUsuario = extras.getInt("idUsuario");
        int idLista = extras.getInt("idLista");
        Usuario usuario = usuarios.get(idUsuario);

        for (Lista l : usuario.getListas()) {
            if (l.getId() == idLista && listaActual == null) {
                listaActual = l;
            }
        }

        final TextView titulo = findViewById(R.id.tvTitulo);
        titulo.setText(listaActual.getTitulo());

        final ListView listado = findViewById(R.id.lvListado);
        Adaptador adaptador = new Adaptador(this, listaActual.getElementos());
        listado.setAdapter(adaptador);

        final ImageButton more = findViewById(R.id.ibMore);
        more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(ListActivity.this, v);
                popup.getMenuInflater().inflate(R.menu.menu_contex_inlista, popup.getMenu());

                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        return onOptionsItemSelected(item);
                    }
                });

                popup.show();
            }
        });

        final TextView volver = findViewById(R.id.tvVolver);

        volver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        final AppCompatButton addElemento = findViewById(R.id.btnAddElement);

        addElemento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ListActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_context_element, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if(id == R.id.moEditar || id == R.id.moFijar ||id == R.id.moEliminar){
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int opcion = item.getItemId();

        if(opcion == R.id.moCompartir || opcion == R.id.moCopiarEnlace || opcion == R.id.moEditar || opcion == R.id.moEliminar){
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