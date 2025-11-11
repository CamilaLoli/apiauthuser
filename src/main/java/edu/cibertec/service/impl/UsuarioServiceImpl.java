package edu.cibertec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import edu.cibertec.entity.Roles;
import edu.cibertec.entity.UsuarioEntity;
import edu.cibertec.repository.UsuarioRepository;
import edu.cibertec.service.UsuarioService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder codificador;

    @Override
    public List<UsuarioEntity> listaUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public UsuarioEntity obtenerUsuario(Integer usuario) {
        return usuarioRepository.findById(usuario).orElse(null);
    }

    @Override
    public UsuarioEntity registrarCliente(UsuarioEntity usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Email ya registrado");
        }
        usuario.setPassword(codificador.encode(usuario.getPassword()));
        usuario.setRole(Roles.CUSTOMER);
        return usuarioRepository.save(usuario);
    }

}
