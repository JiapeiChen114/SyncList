package com.synclist.backend.service;

import com.synclist.backend.dto.LoginRequest;
import com.synclist.backend.dto.RegistroRequest;
import com.synclist.backend.dto.UsuarioResponse;
import com.synclist.backend.model.Usuario;
import com.synclist.backend.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse registrar(RegistroRequest registroRequest){
        if(usuarioRepository.existsByEmail(registroRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El email ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(registroRequest.nombre());
        usuario.setEmail(registroRequest.email());
        usuario.setContrasena(passwordEncoder.encode(registroRequest.contrasena()));

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return new UsuarioResponse(usuarioGuardado.getId(), usuarioGuardado.getNombre(), usuarioGuardado.getEmail());
    }

    public UsuarioResponse login(LoginRequest request){
        Usuario usuario = usuarioRepository.findUsuarioByEmail(request.email())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));

        if(!passwordEncoder.matches(request.contrasena(), usuario.getContrasena())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getEmail());
    }
}
