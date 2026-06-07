package com.example.demo;

import com.example.demo.entity.Usuario;
import com.example.demo.enums.Role;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner init(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (usuarioRepository.count() == 0) {

                Usuario admin = new Usuario();
                admin.setNome("Administrador");
                admin.setEmail("admin@admin.com");
                admin.setSenha(
                        passwordEncoder.encode("123456"));
                admin.setRole(Role.ADMIN);

                Usuario tecnico = new Usuario();
                tecnico.setNome("Tecnico");
                tecnico.setEmail("tecnico@teste.com");
                tecnico.setSenha(
                        passwordEncoder.encode("123456"));
                tecnico.setRole(Role.TECNICO);

                Usuario cliente = new Usuario();
                cliente.setNome("Cliente");
                cliente.setEmail("cliente@teste.com");
                cliente.setSenha(
                        passwordEncoder.encode("123456"));
                cliente.setRole(Role.CLIENTE);

                usuarioRepository.save(admin);
                usuarioRepository.save(tecnico);
                usuarioRepository.save(cliente);

                System.out.println(
                        "Usuarios iniciais criados!");
            }
        };
    }
}