package com.odontocore.interfaces;

import com.odontocore.model.Usuario;
import java.util.List;

public interface UsuarioDAO {

    public Usuario validarUsuario(String nombreUsuario, String password);
    public int registrar(Usuario usuario);
    public int actualizar(Usuario usuario);
    public int eliminar(int idUsuario);
    public Usuario buscarPorId(int idUsuario);
    public Usuario buscarPorNombreUsuario(String nombreUsuario);
    public List<Usuario> listar();

}