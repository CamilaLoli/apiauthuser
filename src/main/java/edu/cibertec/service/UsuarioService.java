package edu.cibertec.service;

import java.util.List;

import edu.cibertec.entity.UsuarioEntity;

public interface UsuarioService {
    public List<UsuarioEntity> listaUsuarios();

    public UsuarioEntity obtenerUsuario(Integer idUsuario);

    public UsuarioEntity registrarCliente(UsuarioEntity usuario);

    /* 
    public UsuarioEntity actualizarCliente(UsuarioEntity usuario);

    public void eliminarCliente(Integer idUsuario);
    */

}
