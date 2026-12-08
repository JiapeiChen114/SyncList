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

import java.util.List;
import java.util.stream.Collectors;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final EditText campoEmail = findViewById(R.id.etEmail);
        final EditText campoPassword = findViewById(R.id.etContra);
        final AppCompatButton login = findViewById(R.id.btnIniciarSesion);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = campoEmail.getText().toString();
                String password = campoPassword.getText().toString();

                if(email.isEmpty() && password.isEmpty()){

                    campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                    campoPassword.setBackgroundResource(R.drawable.campo_form_incorrecto);

                    Toast.makeText(LoginActivity.this, "Por favor, rellene todos los campos", Toast.LENGTH_SHORT).show();

                } else if (email.isEmpty()) {

                    campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                    Toast.makeText(LoginActivity.this, "El correo es obligatorio", Toast.LENGTH_SHORT).show();

                } else if (password.isEmpty()) {

                    campoPassword.setBackgroundResource(R.drawable.campo_form_incorrecto);
                    Toast.makeText(LoginActivity.this, "La contraseña es obligatoria", Toast.LENGTH_SHORT).show();

                }else{
                    List<Usuario> usuarioEnc = usuarios.stream().filter(usuario -> usuario.getEmail().equals(email)).collect(Collectors.toList());

                    if(usuarioEnc.isEmpty()){
                        campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                        Toast.makeText(LoginActivity.this, "Correo incorrecto", Toast.LENGTH_SHORT).show();
                    }else{
                        Usuario usuario = usuarioEnc.get(0);

                        if (!usuario.getContra().equals(password)){
                            campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                            campoPassword.setBackgroundResource(R.drawable.campo_form_incorrecto);
                            Toast.makeText(LoginActivity.this, "Contraseña o correo incorrectos", Toast.LENGTH_SHORT).show();
                        }else{
                            Intent intentLog = new Intent(LoginActivity.this, HomeActivity.class);
                            intentLog.putExtra("idUsuario", usuarios.indexOf(usuario));
                            startActivity(intentLog);
                        }
                    }
                }
            }
        });

        cambiarCampoError(campoEmail);
        cambiarCampoError(campoPassword);

        final AppCompatButton registro = findViewById(R.id.btnCrearCuenta);

        registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentReg = new Intent(LoginActivity.this, RegistroActivity.class);
                startActivity(intentReg);
            }
        });

        final ImageButton visibilidad = findViewById(R.id.ibVisib);
        final boolean[] visible = {false};
        final Typeface estiloFuente = campoPassword.getTypeface();

        visibilidad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!visible[0]){
                    visibilidad.setImageResource(R.drawable.ic_visibility_on);
                    campoPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    visible[0] = true;
                }else{
                    visibilidad.setImageResource(R.drawable.ic_visibility_off);
                    campoPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    visible[0] = false;
                }

                campoPassword.setTypeface(estiloFuente);
                campoPassword.setSelection(campoPassword.getText().length());
            }
        });

        final TextView recupContra = findViewById(R.id.tvRecupContra);

        recupContra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Futura implementación", Toast.LENGTH_SHORT).show();
            }
        });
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