package com.odontocore.interfaces;

import com.odontocore.model.Odontologo;
import java.util.List;

public interface OdontologoDAO {

    public int registrar(Odontologo odontologo);
    public int actualizar(Odontologo odontologo);
//podria ser para activar o desactivar, no necesariamentee eliminar
    public int cambiarEstado(int idOdontologo, boolean activo);
    public Odontologo buscarPorId(int idOdontologo);
 //podriamos listar solo los activos
    public List<Odontologo> listarActivos();
    public List<Odontologo> listarTodos();

}