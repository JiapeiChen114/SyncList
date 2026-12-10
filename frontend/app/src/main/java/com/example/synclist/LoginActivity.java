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

public class LoginActivity extends AppCompatActivity {
    private static final String LOGIN_URL = ApiConfig.BASE_URL + "api/auth/login";
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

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
        final AppCompatButton btnLogin = findViewById(R.id.btnIniciarSesion);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = campoEmail.getText().toString().trim();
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
                }else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                    Toast.makeText(LoginActivity.this, "Introduce un correo electrónico válido", Toast.LENGTH_SHORT).show();
                } else {
                    btnLogin.setEnabled(false);
                    hacerLogin(email, password, campoEmail, campoPassword, btnLogin);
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

    private void hacerLogin(String email, String password, EditText campoEmail, EditText campoPassword, AppCompatButton loginBtn){
        executorService.execute(()->{
            HttpURLConnection con = null;

            try{
                URL url = new URL(LOGIN_URL);
                con = (HttpURLConnection) url.openConnection();

                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                con.setRequestProperty("Accept", "application/json");
                con.setConnectTimeout(8000);
                con.setReadTimeout(8000);
                con.setDoOutput(true);

                JSONObject cuerpo = new JSONObject();
                cuerpo.put("email", email);
                cuerpo.put("contrasena", password);

                try(OutputStream os = con.getOutputStream()){
                    os.write(cuerpo.toString().getBytes(StandardCharsets.UTF_8));
                }

                int codigo = con.getResponseCode();
                String respuesta = leerRespuesta(codigo>=200 && codigo<300 ? con.getInputStream() : con.getErrorStream());

                runOnUiThread(()->{
                    loginBtn.setEnabled(true);

                    if(codigo==HttpURLConnection.HTTP_OK){
                        try{
                            JSONObject jsonResp = new JSONObject(respuesta);
                            long idUsuario = jsonResp.optLong("id", -1L);
                            String nombreUsuario = jsonResp.optString("nombre", "");
                            String emailUsuario = jsonResp.optString("email", email);

                            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);

                            intent.putExtra("idUsuario", idUsuario);
                            intent.putExtra("nombreUsuario", nombreUsuario);
                            intent.putExtra("emailUsuario", emailUsuario);

                            startActivity(intent);
                        }catch (Exception e){
                            Toast.makeText(this, "Error al leer la respuesta del servidor", Toast.LENGTH_SHORT).show();
                        }
                    } else if (codigo==HttpURLConnection.HTTP_UNAUTHORIZED || codigo==HttpURLConnection.HTTP_BAD_REQUEST || codigo == HttpURLConnection.HTTP_NOT_FOUND || codigo == HttpURLConnection.HTTP_FORBIDDEN) {
                        campoEmail.setBackgroundResource(R.drawable.campo_form_incorrecto);
                        campoPassword.setBackgroundResource(R.drawable.campo_form_incorrecto);
                        Toast.makeText(this, "Contraseña o correo incorrectos", Toast.LENGTH_SHORT).show();
                    }else{
                        Toast.makeText(this, "Error del servidor (" + codigo + ")", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(()->{
                    loginBtn.setEnabled(true);
                    Toast.makeText(this, "No se pude conectar con el servidor", Toast.LENGTH_SHORT).show();
                });
            }finally {
                if (con!=null){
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
