package com.examen.config;

import com.examen.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.stereotype.Component;

@Component
public class AuthFailureListener implements ApplicationListener<AuthenticationFailureBadCredentialsEvent> {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void onApplicationEvent(AuthenticationFailureBadCredentialsEvent event) {
        String username = event.getAuthentication().getName();
        usuarioRepository.findByUsername(username).ifPresent(usuario -> {
            if (usuario.getBloqueo() == 0) {
                usuarioRepository.incrementarIntentos(username);
                if (usuario.getIntentos() + 1 >= 5) {
                    usuarioRepository.bloquearCuenta(username);
                }
            }
        });
    }
}