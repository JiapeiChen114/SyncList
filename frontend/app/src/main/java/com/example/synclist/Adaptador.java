package com.example.synclist;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.synclist.modelOld.Elemento;

import java.util.List;

public class Adaptador extends ArrayAdapter<Elemento> {
    private List<Elemento> elementos;
    public Adaptador(@NonNull Context context, List<Elemento> elementos) {
        super(context,R.layout.elemento, elementos);
        this.elementos = elementos;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater mostrado = LayoutInflater.from(getContext());
        View elemento = mostrado.inflate(R.layout.elemento, parent, false);
        ((Activity) getContext()).registerForContextMenu(elemento);
        Elemento item = elementos.get(position);

        TextView nombre = elemento.findViewById(R.id.tvTitulo);
        TextView addBy = elemento.findViewById(R.id.tvAutor);

        nombre.setText(item.getNombre());
        addBy.setText("Añadido por " + item.getAddBy());

        //Expandir elemento
        ImageButton expandir = elemento.findViewById(R.id.ibExpandir);
        LinearLayout lyDetalles = elemento.findViewById(R.id.lyExpandido);
        TextView descripcion = elemento.findViewById(R.id.tvDescripcion);
        LinearLayout lyImagenes = elemento.findViewById(R.id.lyImagenes);

        if(!item.isEstaExpandido()){
            expandir.setImageResource(R.drawable.ic_arrow_down);
            lyDetalles.setVisibility(View.GONE);
        }else{
            expandir.setImageResource(R.drawable.ic_arrow_up);
            lyDetalles.setVisibility(View.VISIBLE);
        }

        expandir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(item.isEstaExpandido()){
                    expandir.setImageResource(R.drawable.ic_arrow_down);
                    lyDetalles.setVisibility(View.GONE);
                    item.setEstaExpandido(false);
                }else{
                    expandir.setImageResource(R.drawable.ic_arrow_up);
                    lyDetalles.setVisibility(View.VISIBLE);
                    item.setEstaExpandido(true);
                }
            }
        });

        //Descripcion
        String texto = item.getDescripcion();

        if(texto == null || texto.isEmpty()){
            descripcion.setVisibility(View.GONE);
        }else{
            descripcion.setVisibility(View.VISIBLE);
            descripcion.setText(texto);
        }

        //Imagenes
        lyImagenes.removeAllViews();
        List<Integer> imagenes = item.getImagenes();

        if(imagenes!=null && !imagenes.isEmpty()){
            lyImagenes.setVisibility(View.VISIBLE);

            int anchoPx = dpToPx(getContext(), 160);
            int altoPx = dpToPx(getContext(), 110);
            int margenPx = dpToPx(getContext(), 8);

            for(int i=0; i< imagenes.size(); i++){
                ImageView imagen = new ImageView(getContext());
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(anchoPx, altoPx);

                if(i<imagenes.size()-1){
                    params.setMarginEnd(margenPx);
                }

                imagen.setLayoutParams(params);
                imagen.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imagen.setImageResource(imagenes.get(i));

                lyImagenes.addView(imagen);
            }
        }else{
            lyImagenes.setVisibility(View.GONE);
        }

        //Marcar elemento como completado
        CheckBox check = elemento.findViewById(R.id.cbCheck);

        if(item.isCompletado()){
            check.setChecked(true);
            nombre.setTextColor(Color.parseColor("#85808A"));
        }else{
            check.setChecked(false);
            nombre.setTextColor(Color.parseColor("#30243A"));
        }

        check.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                item.setCompletado(isChecked);

                if(item.isCompletado()){
                    nombre.setTextColor(Color.parseColor("#85808A"));
                }else{
                    nombre.setTextColor(Color.parseColor("#30243A"));
                }
            }
        });

        return elemento;
    }

    private int dpToPx(Context context, int dp) {
        return Math.round(dp * context.getResources().getDisplayMetrics().density);
    }
}
