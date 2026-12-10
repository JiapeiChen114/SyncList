package com.example.synclist;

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

import com.example.synclist.network.ApiConfig;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroActivity extends AppCompatActivity {
    private static final String REGISTER_URL = ApiConfig.BASE_URL + "api/auth/register";
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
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
                String email = campoEmail.getText().toString().trim();
                String user = campoUser.getText().toString().trim();
                String contra1 = campoContra1.getText().toString();
                String contra2 = campoContra2.getText().toString();

                if(email.isEmpty() || user.isEmpty() || contra1.isEmpty() || contra2.isEmpty()){
                    Toast.makeText(RegistroActivity.this, "No se permiten campos vacíos", Toast.LENGTH_SHORT).show();

                    validarCampoVacio(email, campoEmail);
                    validarCampoVacio(user, campoUser);
                    validarCampoVacio(contra1, campoContra1);
                    validarCampoVacio(contra2, campoContra2);
                } else if(contra1.length()<CARACTERES_MIN){
                    marcarCampoIncorrecto(campoContra1);
                    requisitos.setTextColor(getResources().getColor(R.color.red));
                    Toast.makeText(RegistroActivity.this, "La contraseña tiene que tener más de " + CARACTERES_MIN, Toast.LENGTH_SHORT).show();
                }else if(!contra1.equals(contra2)){
                    marcarCampoIncorrecto(campoContra2);
                    Toast.makeText(RegistroActivity.this, "Las contraseñas son distintas", Toast.LENGTH_SHORT).show();
                }else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                    Toast.makeText(RegistroActivity.this, "Introduce un correo electrónico válido", Toast.LENGTH_SHORT).show();
                }else{
                    btnRegistrar.setEnabled(false);
                    hacerRegistro(user, email, contra1, campoEmail, btnRegistrar);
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

    private void hacerRegistro(String nombre, String email, String contrasena, EditText campoEmail, AppCompatButton btnRegistrar){
        executorService.execute(()->{
            HttpURLConnection con = null;

            try {
                URL url = new URL(REGISTER_URL);
                con = (HttpURLConnection) url.openConnection();

                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                con.setRequestProperty("Accept", "application/json");
                con.setConnectTimeout(8000);
                con.setReadTimeout(8000);
                con.setDoOutput(true);

                JSONObject cuerpo = new JSONObject();
                cuerpo.put("nombre", nombre);
                cuerpo.put("email", email);
                cuerpo.put("contrasena", contrasena);

                try(OutputStream os = con.getOutputStream()){
                    os.write(cuerpo.toString().getBytes(StandardCharsets.UTF_8));
                }

                int codigo = con.getResponseCode();
                String respuesta = leerRespuesta(codigo>=200 && codigo<300 ? con.getInputStream() : con.getErrorStream());

                runOnUiThread(()->{
                    btnRegistrar.setEnabled(true);

                    if(codigo==HttpURLConnection.HTTP_CREATED || codigo==HttpURLConnection.HTTP_OK){
                        try{
                            JSONObject jsonResp = new JSONObject(respuesta);
                            long idUsuario = jsonResp.optLong("id", -1L);
                            String nombreUsuario = jsonResp.optString("nombre", nombre);
                            String emailUsuario = jsonResp.optString("email", email);

                            Toast.makeText(this, "Cuenta creada correctamente", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(RegistroActivity.this, HomeActivity.class);

                            intent.putExtra("idUsuario", idUsuario);
                            intent.putExtra("nombreUsuario", nombreUsuario);
                            intent.putExtra("emailUsuario", emailUsuario);

                            startActivity(intent);
                        } catch (Exception e) {
                            Toast.makeText(this, "Error al leer la respuesta del servidor", Toast.LENGTH_SHORT).show();
                        }
                    } else if (codigo==HttpURLConnection.HTTP_CONFLICT) {
                        marcarCampoIncorrecto(campoEmail);
                        Toast.makeText(this, "Ya existe una cuenta con este correo", Toast.LENGTH_SHORT).show();
                    } else if (codigo==HttpURLConnection.HTTP_BAD_REQUEST) {
                        Toast.makeText(this, "Datos de registro no válidos", Toast.LENGTH_SHORT).show();
                    }else {
                        Toast.makeText(this, "Error del servidor (" + codigo + ")", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(()->{
                    btnRegistrar.setEnabled(true);
                    Toast.makeText(this, "No se pudo conectar con el servidor", Toast.LENGTH_SHORT).show();
                });
            }finally {
                if(con!=null){
                    con.disconnect();
                }
            }
        });
    }

    private String leerRespuesta(InputStream is){
        if(is==null){
            return "";
        }

        StringBuilder sb = new StringBuilder();

        try(BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
            String linea;

            while ((linea = br.readLine())!=null){
                sb.append(linea);
            }
        }catch (Exception e){
        }

        return sb.toString();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdownNow();
    }
}