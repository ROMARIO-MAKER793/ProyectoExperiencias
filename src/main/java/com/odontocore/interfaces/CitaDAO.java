package com.odontocore.interfaces;

import com.odontocore.model.Cita;
import java.util.Date;
import java.util.List;

public interface CitaDAO {

    public int registrar(Cita cita);
    public int actualizar(Cita cita);
    public int actualizarEstado(int idCita, String nuevoEstado);
    public Cita buscarPorId(int idCita);
    public List<Cita> listarPorFecha(Date fecha);
    public List<Cita> listarPorPaciente(int idPaciente);
    public List<Cita> listarPorOdontologoYFecha(int idOdontologo, Date fecha);
    public List<Cita> listarPorEstado(String estado); 
    public List<Cita> listarTodas();
    
    public boolean verificarDisponibilidad(int idOdontologo, Date fechaHora);

}