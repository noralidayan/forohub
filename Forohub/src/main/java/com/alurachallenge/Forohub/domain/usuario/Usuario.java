package com.alurachallenge.Forohub.domain.usuario;

import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String username;
    private String password;
    private boolean activo = true;

    public Usuario(RegistroUsuarioDTO dto, BCryptPasswordEncoder passwordEncoder) {
        this.name = dto.name();
        this.email = dto.email();
        this.username = dto.username();
        this.password = passwordEncoder.encode(dto.password());
        this.activo = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void actualizarUsuario(ActualizacionUsuarioDTO dto, BCryptPasswordEncoder passwordEncoder) {
        if (dto.name() != null && !dto.name().isEmpty()) this.name = dto.name();
        if (dto.email() != null && !dto.email().isEmpty()) this.email = dto.email();
        if (dto.username() != null && !dto.username().isEmpty()) this.username = dto.username();
        if (dto.password() != null && !dto.password().isEmpty()) this.password = passwordEncoder.encode(dto.password());
    }

    public void desactivarUsuario() {
        this.activo = false;
    }

    public void actualizacionUsuario(@Valid ActualizacionUsuarioDTO actualizacionUsuarioDTO) {
    }
}