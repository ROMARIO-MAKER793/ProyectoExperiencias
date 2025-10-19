package com.odontocore.interfaces;

import com.odontocore.model.Paciente;
import java.util.List;

public interface PacienteDAO {

    public int registrar(Paciente paciente);
    public int actualizar(Paciente paciente);
    public int eliminar(int idPaciente);
    public Paciente buscarPorDni(String dni);
    public Paciente buscarPorId(int idPaciente);
    public List<Paciente> listar();

}