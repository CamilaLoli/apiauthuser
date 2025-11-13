package edu.cibertec.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "usuario")
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idusuario")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer idUsuario;
    
    @Column(name = "nombrecompleto")
    @NotBlank(message="El nombre completo es obligatorio")
    @Size(min=10, max=70, message="El nombre debe tener, al menos, 10 caracteres")
    private String nombreCompleto;

    @Column(name = "email")
    @NotBlank(message="El email es obligatorio")
    private String email;

    @Column(name = "password")
    @NotBlank(message="La contraseña es obligatoria")
    @Size(min=8, message="La contraseña debe tener, al menos, 8 caracteres")
    private String password;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    Roles role;
}
