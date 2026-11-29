package com.tiendaMuebles.tienda.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.RolRepository;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;

@Component
public class AdminInicial implements CommandLineRunner {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private RolRepository rolRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByCorreo("admin@tienda.cl")) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setCorreo("admin@tienda.cl");
            admin.setPassword(passwordEncoder.encode("Admin12345"));
            admin.setRol(rolRepository.findByNombre("ADMIN").orElseThrow());
            usuarioRepository.save(admin);
        }
    }
}