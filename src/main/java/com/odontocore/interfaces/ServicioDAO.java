package com.odontocore.interfaces;

import com.odontocore.model.Servicio;
import java.util.List;


public interface ServicioDAO {

    public int registrar(Servicio servicio);
    public int actualizar(Servicio servicio);
    public int eliminar(int idServicio);
    public Servicio buscarPorId(int idServicio);
    public List<Servicio> listar();

}