package com.examen.service;

import com.examen.modelo.Usuario;
import com.examen.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username).orElse(null);
    }

    public String validarLogin(String username, String password) {

        Usuario usuario = usuarioRepository.findByUsername(username).orElse(null);

        if (usuario == null) {
            return "Usuario no encontrado";
        }

        if (usuario.getBloqueo() == 1) {
            return "Cuenta bloqueada";
        }

        if (!usuario.getPassword().equals(password)) {
            usuarioRepository.incrementarIntentos(username);

            // Si llega a 5 intentos se bloquea
            if (usuario.getIntentos() + 1 >= 5) {
                usuarioRepository.bloquearCuenta(username);
                return "Cuenta bloqueada";
            }

            return "Credenciales incorrectas";
        }

        // Login exitoso, reiniciar intentos
        usuarioRepository.reiniciarIntentos(username);
        return "ok";
    }

    public void guardar(Usuario usuario) {
        usuarioRepository.save(usuario);
    }
}