package com.odontocore.dao;

import com.odontocore.interfaces.PacienteDAO;
import com.odontocore.model.Paciente;
import com.odontocore.util.MySqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAOImpl implements PacienteDAO {

    @Override
    public int registrar(Paciente paciente) {
        int resultado = 0; //Para saber si se registró (1) o no (0)
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "INSERT INTO Paciente (dni, nombres, apellidos, telefono, email, fechaRegistro) VALUES (?, ?, ?, ?, ?, CURDATE())";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, paciente.getDni());
            pstm.setString(2, paciente.getNombres());
            pstm.setString(3, paciente.getApellidos());
            pstm.setString(4, paciente.getTelefono());
            pstm.setString(5, paciente.getEmail());

            resultado = pstm.executeUpdate(); //ejecuta y guarda el número de filas afectadas

        } catch (SQLException e) {
            System.err.println("Error al registrar paciente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public int actualizar(Paciente paciente) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Paciente SET dni = ?, nombres = ?, apellidos = ?, telefono = ?, email = ? WHERE idPaciente = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, paciente.getDni());
            pstm.setString(2, paciente.getNombres());
            pstm.setString(3, paciente.getApellidos());
            pstm.setString(4, paciente.getTelefono());
            pstm.setString(5, paciente.getEmail());
            pstm.setInt(6, paciente.getIdPaciente());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar paciente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public int eliminar(int idPaciente) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "DELETE FROM Paciente WHERE idPaciente = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idPaciente);

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar paciente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public Paciente buscarPorDni(String dni) {
        Paciente pacienteEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Paciente WHERE dni = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, dni);
            rs = pstm.executeQuery();

            if (rs.next()) {
                pacienteEncontrado = new Paciente();
                pacienteEncontrado.setIdPaciente(rs.getInt("idPaciente"));
                pacienteEncontrado.setDni(rs.getString("dni"));
                pacienteEncontrado.setNombres(rs.getString("nombres"));
                pacienteEncontrado.setApellidos(rs.getString("apellidos"));
                pacienteEncontrado.setTelefono(rs.getString("telefono"));
                pacienteEncontrado.setEmail(rs.getString("email"));
                pacienteEncontrado.setFechaRegistro(rs.getDate("fechaRegistro"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar paciente por DNI: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return pacienteEncontrado;
    }

    @Override
    public Paciente buscarPorId(int idPaciente) {
        Paciente pacienteEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Paciente WHERE idPaciente = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idPaciente);
            rs = pstm.executeQuery();

            if (rs.next()) {
                 pacienteEncontrado = new Paciente();
                // Mapeo igual que en buscarPorDni
                pacienteEncontrado.setIdPaciente(rs.getInt("idPaciente"));
                pacienteEncontrado.setDni(rs.getString("dni"));
                pacienteEncontrado.setNombres(rs.getString("nombres"));
                pacienteEncontrado.setApellidos(rs.getString("apellidos"));
                pacienteEncontrado.setTelefono(rs.getString("telefono"));
                pacienteEncontrado.setEmail(rs.getString("email"));
                pacienteEncontrado.setFechaRegistro(rs.getDate("fechaRegistro"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar paciente por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return pacienteEncontrado;
    }

    @Override
    public List<Paciente> listar() {
        List<Paciente> listaPacientes = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Paciente ORDER BY apellidos, nombres";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Paciente paciente = new Paciente();
                // Mapeo igual que en buscarPorDni
                paciente.setIdPaciente(rs.getInt("idPaciente"));
                paciente.setDni(rs.getString("dni"));
                paciente.setNombres(rs.getString("nombres"));
                paciente.setApellidos(rs.getString("apellidos"));
                paciente.setTelefono(rs.getString("telefono"));
                paciente.setEmail(rs.getString("email"));
                paciente.setFechaRegistro(rs.getDate("fechaRegistro"));
                listaPacientes.add(paciente);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar pacientes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return listaPacientes;
    }
}