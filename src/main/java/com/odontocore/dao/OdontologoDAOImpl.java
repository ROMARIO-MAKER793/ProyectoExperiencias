package com.odontocore.dao;

import com.odontocore.interfaces.OdontologoDAO;
import com.odontocore.model.Odontologo;
import com.odontocore.util.MySqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OdontologoDAOImpl implements OdontologoDAO {

    @Override
    public int registrar(Odontologo odontologo) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "INSERT INTO Odontologo (nombres, apellidos, especialidad, activo) VALUES (?, ?, ?, ?)";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, odontologo.getNombres());
            pstm.setString(2, odontologo.getApellidos());
            pstm.setString(3, odontologo.getEspecialidad());
            pstm.setBoolean(4, odontologo.isActivo()); // Asumiendo que se registra como activo por defecto o se pasa el valor

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al registrar odontólogo: " + e.getMessage());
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
    public int actualizar(Odontologo odontologo) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Odontologo SET nombres = ?, apellidos = ?, especialidad = ?, activo = ? WHERE idOdontologo = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, odontologo.getNombres());
            pstm.setString(2, odontologo.getApellidos());
            pstm.setString(3, odontologo.getEspecialidad());
            pstm.setBoolean(4, odontologo.isActivo());
            pstm.setInt(5, odontologo.getIdOdontologo());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar odontólogo: " + e.getMessage());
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
    public int cambiarEstado(int idOdontologo, boolean activo) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Odontologo SET activo = ? WHERE idOdontologo = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setBoolean(1, activo);
            pstm.setInt(2, idOdontologo);

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al cambiar estado del odontólogo: " + e.getMessage());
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
    public Odontologo buscarPorId(int idOdontologo) {
        Odontologo odontoEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Odontologo WHERE idOdontologo = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idOdontologo);
            rs = pstm.executeQuery();

            if (rs.next()) {
                odontoEncontrado = new Odontologo();
                odontoEncontrado.setIdOdontologo(rs.getInt("idOdontologo"));
                odontoEncontrado.setNombres(rs.getString("nombres"));
                odontoEncontrado.setApellidos(rs.getString("apellidos"));
                odontoEncontrado.setEspecialidad(rs.getString("especialidad"));
                odontoEncontrado.setActivo(rs.getBoolean("activo"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar odontólogo por ID: " + e.getMessage());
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
        return odontoEncontrado;
    }

    @Override
    public List<Odontologo> listarActivos() {
        List<Odontologo> listaOdontos = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Odontologo WHERE activo = TRUE ORDER BY apellidos, nombres";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Odontologo odonto = new Odontologo();
                odonto.setIdOdontologo(rs.getInt("idOdontologo"));
                odonto.setNombres(rs.getString("nombres"));
                odonto.setApellidos(rs.getString("apellidos"));
                odonto.setEspecialidad(rs.getString("especialidad"));
                odonto.setActivo(rs.getBoolean("activo"));
                listaOdontos.add(odonto);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar odontólogos activos: " + e.getMessage());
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
        return listaOdontos;
    }

    @Override
    public List<Odontologo> listarTodos() {
        List<Odontologo> listaOdontos = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Odontologo ORDER BY apellidos, nombres";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Odontologo odonto = new Odontologo();
                // Mapeo igual que en listarActivos
                odonto.setIdOdontologo(rs.getInt("idOdontologo"));
                odonto.setNombres(rs.getString("nombres"));
                odonto.setApellidos(rs.getString("apellidos"));
                odonto.setEspecialidad(rs.getString("especialidad"));
                odonto.setActivo(rs.getBoolean("activo"));
                listaOdontos.add(odonto);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar todos los odontólogos: " + e.getMessage());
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
        return listaOdontos;
    }
}