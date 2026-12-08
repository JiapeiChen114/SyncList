package com.example.synclist;

import static com.example.synclist.model.DatosPrueba.usuarios;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.synclist.model.Usuario;

public class RegistroActivity extends AppCompatActivity {
    private final int CARACTERES_MIN = 8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.registro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final EditText campoEmail = findViewById(R.id.etEmail);
        final EditText campoUser = findViewById(R.id.etUser);
        final EditText campoContra1 = findViewById(R.id.etContra1);
        final EditText campoContra2 = findViewById(R.id.etContra2);
        final TextView requisitos = findViewById(R.id.tvRequisito);
        final AppCompatButton btnRegistrar = findViewById(R.id.btnCrearCuenta);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = campoEmail.getText().toString();
                String user = campoUser.getText().toString();
                String contra1 = campoContra1.getText().toString();
                String contra2 = campoContra2.getText().toString();

                if(email.isEmpty() || user.isEmpty() || contra1.isEmpty() || contra2.isEmpty()){
                    Toast.makeText(RegistroActivity.this, "No se permiten campos vacíos", Toast.LENGTH_SHORT).show();

                    validarCampoVacio(email, campoEmail);
                    validarCampoVacio(user, campoUser);
                    validarCampoVacio(contra1, campoContra1);
                    validarCampoVacio(contra2, campoContra2);
                } else if (usuarios.stream().anyMatch(usuario -> usuario.getEmail().equals(email))) {
                    marcarCampoIncorrecto(campoEmail);
                    Toast.makeText(RegistroActivity.this, "Ya existe una cuenta con este correo", Toast.LENGTH_SHORT).show();
                } else if(contra1.length()<CARACTERES_MIN){
                    marcarCampoIncorrecto(campoContra1);
                    requisitos.setTextColor(getResources().getColor(R.color.red));
                    Toast.makeText(RegistroActivity.this, "La contraseña tiene que tener más de " + CARACTERES_MIN, Toast.LENGTH_SHORT).show();
                }else if(!contra1.equals(contra2)){
                    marcarCampoIncorrecto(campoContra2);
                    Toast.makeText(RegistroActivity.this, "Las contraseñas son distintas", Toast.LENGTH_SHORT).show();
                }else{
                    Usuario nuevoUsuario = new Usuario(email, user, contra1);
                    usuarios.add(nuevoUsuario);
                    Intent intentReg = new Intent(RegistroActivity.this, HomeActivity.class);
                    intentReg.putExtra("idUsuario", usuarios.indexOf(nuevoUsuario));
                    startActivity(intentReg);
                }

            }
        });

        cambiarCampoError(campoEmail);
        cambiarCampoError(campoUser);
        cambiarCampoError(campoContra1);
        cambiarCampoError(campoContra2);

        campoContra1.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if(campoContra1.getText().length() >= CARACTERES_MIN){
                    requisitos.setTextColor(getResources().getColor(R.color.textoAuxiliar));
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });

        final ImageButton visibilidad1 = findViewById(R.id.ibVisib1);
        final ImageButton visibilidad2 = findViewById(R.id.ibVisib2);
        final Typeface estiloFuente = campoContra1.getTypeface();

        manejarVisibilidad(visibilidad1, campoContra1, estiloFuente);
        manejarVisibilidad(visibilidad2, campoContra2, estiloFuente);

        final TextView login = findViewById(R.id.tvLogin);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentLog = new Intent(RegistroActivity.this, LoginActivity.class);
                startActivity(intentLog);
            }
        });
    }

    private static void marcarCampoIncorrecto(EditText campo) {
        campo.setBackgroundResource(R.drawable.campo_form_incorrecto);
    }

    private static void manejarVisibilidad(ImageButton visibilidad, EditText campoContra, Typeface estiloFuente) {
        final boolean[] visible = {false};

        visibilidad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!visible[0]){
                    visibilidad.setImageResource(R.drawable.ic_visibility_on);
                    campoContra.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    visible[0] = true;
                }else{
                    visibilidad.setImageResource(R.drawable.ic_visibility_off);
                    campoContra.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    visible[0] = false;
                }

                campoContra.setTypeface(estiloFuente);
                campoContra.setSelection(campoContra.getText().length());
            }
        });
    }

    private static void validarCampoVacio(String textoCampo, EditText campo) {
        if(textoCampo.isEmpty()){
            marcarCampoIncorrecto(campo);
        }
    }

    private static void cambiarCampoError(EditText campo) {
        campo.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                campo.setBackgroundResource(R.drawable.campo_form);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });
    }
}