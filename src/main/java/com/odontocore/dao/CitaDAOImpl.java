package com.odontocore.dao;

import com.odontocore.interfaces.CitaDAO;
import com.odontocore.model.Cita;
import com.odontocore.model.Odontologo;
import com.odontocore.model.Paciente;
import com.odontocore.model.Servicio;
import com.odontocore.util.MySqlConexion;

import java.sql.*; 
import java.util.ArrayList;
import java.util.List;

import java.util.Date;

public class CitaDAOImpl implements CitaDAO {

  
    @Override
    public int registrar(Cita cita) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "INSERT INTO Cita (fechaHora, estadoCita, idPaciente, idOdontologo) VALUES (?, ?, ?, ?)";
        String sql2 = "INSERT INTO CitaServicio (idCita, idServicio) VALUES (?, ?)";

        try {
            cn = MySqlConexion.getConexion();
            cn.setAutoCommit(false); // ✅ para hacer transacción

            // 1. Insertar en tabla Cita
            pstm = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setTimestamp(1, new Timestamp(cita.getFechaHora().getTime()));
            pstm.setString(2, cita.getEstadoCita());
            pstm.setInt(3, cita.getIdPaciente());
            pstm.setInt(4, cita.getIdOdontologo());
            resultado = pstm.executeUpdate();

            // 2. Obtener ID generado
            rs = pstm.getGeneratedKeys();
            int idGenerado = 0;
            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }

            // 3. Insertar en tabla CitaServicio
            if (idGenerado > 0 && cita.getIdServicio() > 0) {
                PreparedStatement ps2 = cn.prepareStatement(sql2);
                ps2.setInt(1, idGenerado);
                ps2.setInt(2, cita.getIdServicio());
                ps2.executeUpdate();
                ps2.close();
            }

            cn.commit(); // ✅ confirmar todo
            System.out.println("✅ Cita registrada correctamente con servicio.");

        } catch (SQLException e) {
            try {
                if (cn != null) cn.rollback(); // ❌ si algo falla
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.err.println("Error al registrar cita: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return resultado;
    }


    @Override
    public int actualizar(Cita cita) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Cita SET fechaHora = ?, estadoCita = ?, idPaciente = ?, idOdontologo = ? WHERE idCita = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);

            pstm.setTimestamp(1, new Timestamp(cita.getFechaHora().getTime()));
            pstm.setString(2, cita.getEstadoCita());
            pstm.setInt(3, cita.getIdPaciente());
            pstm.setInt(4, cita.getIdOdontologo());
            pstm.setInt(5, cita.getIdCita());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar cita: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }
        return resultado;
    }

    @Override
    public int actualizarEstado(int idCita, String nuevoEstado) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Cita SET estadoCita = ? WHERE idCita = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, nuevoEstado);
            pstm.setInt(2, idCita);

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar estado de la cita: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }
        return resultado;
    }

    @Override
    public Cita buscarPorId(int idCita) {
        Cita citaEncontrada = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;

        // 🔹 Incluimos Servicio, pero SIN romper nada del CRUD actual
        String sql = "SELECT c.*, " +
                     "p.nombres AS paciente_nombres, p.apellidos AS paciente_apellidos, " +
                     "o.nombres AS odonto_nombres, o.apellidos AS odonto_apellidos, " +
                     "s.idServicio AS servicio_id, s.nombreServicio AS servicio_nombre " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "LEFT JOIN CitaServicio cs ON c.idCita = cs.idCita " +
                     "LEFT JOIN Servicio s ON cs.idServicio = s.idServicio " +
                     "WHERE c.idCita = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idCita);
            rs = pstm.executeQuery();

            if (rs.next()) {
                citaEncontrada = mapResultSetToCita(rs);

                // 🧩 Agregamos el servicio si existe
                if (rs.getInt("servicio_id") != 0) {
                    Servicio servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("servicio_id"));
                    servicio.setNombreServicio(rs.getString("servicio_nombre"));
                    citaEncontrada.setServicio(servicio);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cita por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return citaEncontrada;
    }

    @Override
    public List<Cita> listarPorFecha(Date fecha) {
        List<Cita> listaCitas = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        //join con filtro por fecha
        String sql = "SELECT c.*, p.nombres as paciente_nombres, p.apellidos as paciente_apellidos, " +
                     "o.nombres as odonto_nombres, o.apellidos as odonto_apellidos " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "WHERE DATE(c.fechaHora) = ? ORDER BY c.fechaHora";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            // Convertir java.util.Date a java.sql.Date
            pstm.setDate(1, new java.sql.Date(fecha.getTime()));
            rs = pstm.executeQuery();

            while (rs.next()) {
                listaCitas.add(mapResultSetToCita(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar citas por fecha: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaCitas;
    }

     @Override
    public List<Cita> listarPorPaciente(int idPaciente) {
        List<Cita> listaCitas = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT c.*, p.nombres as paciente_nombres, p.apellidos as paciente_apellidos, " +
                     "o.nombres as odonto_nombres, o.apellidos as odonto_apellidos " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "WHERE c.idPaciente = ? ORDER BY c.fechaHora DESC";
        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idPaciente);
            rs = pstm.executeQuery();
            while (rs.next()) {
                listaCitas.add(mapResultSetToCita(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar citas por paciente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaCitas;
    }

    @Override
    public List<Cita> listarPorOdontologoYFecha(int idOdontologo, Date fecha) {
        List<Cita> listaCitas = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT c.*, p.nombres as paciente_nombres, p.apellidos as paciente_apellidos, " +
                     "o.nombres as odonto_nombres, o.apellidos as odonto_apellidos " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "WHERE c.idOdontologo = ? AND DATE(c.fechaHora) = ? ORDER BY c.fechaHora";
        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idOdontologo);
            pstm.setDate(2, new java.sql.Date(fecha.getTime()));
            rs = pstm.executeQuery();
            while (rs.next()) {
                listaCitas.add(mapResultSetToCita(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar citas por odontólogo y fecha: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaCitas;
    }

    @Override
    public List<Cita> listarPorEstado(String estado) {
         List<Cita> listaCitas = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT c.*, p.nombres as paciente_nombres, p.apellidos as paciente_apellidos, " +
                     "o.nombres as odonto_nombres, o.apellidos as odonto_apellidos " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "WHERE c.estadoCita = ? ORDER BY c.fechaHora";
        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, estado);
            rs = pstm.executeQuery();
            while (rs.next()) {
                listaCitas.add(mapResultSetToCita(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar citas por estado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaCitas;
    }


    
    @Override
    public List<Cita> listarTodas() {
        List<Cita> listaCitas = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;

        String sql = "SELECT c.idCita, c.fechaHora, c.estadoCita, " +
                     "p.idPaciente, p.nombres AS paciente_nombres, p.apellidos AS paciente_apellidos, " +
                     "o.idOdontologo, o.nombres AS odonto_nombres, o.apellidos AS odonto_apellidos, " +
                     "s.idServicio, s.nombreServicio " +
                     "FROM Cita c " +
                     "JOIN Paciente p ON c.idPaciente = p.idPaciente " +
                     "JOIN Odontologo o ON c.idOdontologo = o.idOdontologo " +
                     "JOIN CitaServicio cs ON c.idCita = cs.idCita " +
                     "JOIN Servicio s ON cs.idServicio = s.idServicio " +
                     "ORDER BY c.fechaHora DESC";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                // Crear objetos relacionados
                Paciente paciente = new Paciente();
                paciente.setIdPaciente(rs.getInt("idPaciente"));
                paciente.setNombres(rs.getString("paciente_nombres"));
                paciente.setApellidos(rs.getString("paciente_apellidos"));

                Odontologo odontologo = new Odontologo();
                odontologo.setIdOdontologo(rs.getInt("idOdontologo"));
                odontologo.setNombres(rs.getString("odonto_nombres"));
                odontologo.setApellidos(rs.getString("odonto_apellidos"));

                Servicio servicio = new Servicio();
                servicio.setIdServicio(rs.getInt("idServicio"));
                servicio.setNombreServicio(rs.getString("nombreServicio"));

                // Crear la cita
                Cita cita = new Cita();
                cita.setIdCita(rs.getInt("idCita"));
                cita.setFechaHora(rs.getTimestamp("fechaHora"));
                cita.setEstadoCita(rs.getString("estadoCita"));
                cita.setPaciente(paciente);
                cita.setOdontologo(odontologo);
                cita.setServicio(servicio);

                listaCitas.add(cita);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar todas las citas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaCitas;
    }


    @Override
    public boolean verificarDisponibilidad(int idOdontologo, Date fechaHora) {
        boolean disponible = true;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT COUNT(*) FROM Cita WHERE idOdontologo = ? AND fechaHora = ? AND estadoCita != 'Cancelada'";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idOdontologo);
            pstm.setTimestamp(2, new Timestamp(fechaHora.getTime()));
            rs = pstm.executeQuery();

            if (rs.next()) {
                disponible = (rs.getInt(1) == 0); //disponible si el conteo es 0
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar disponibilidad: " + e.getMessage());
            e.printStackTrace();
            disponible = false; //si hay error asumir no disponible
        } finally { 
            cerrarRecursos(cn, pstm, rs);
        }
        return disponible;
    }

  //metodos ayuda
    private Cita mapResultSetToCita(ResultSet rs) throws SQLException {
        Cita cita = new Cita();
        cita.setIdCita(rs.getInt("idCita"));
        //obtener como Timestamp y luego convertir a java.util.Date 
        Timestamp ts = rs.getTimestamp("fechaHora");
        if (ts != null) {
            cita.setFechaHora(new Date(ts.getTime()));
        }
        cita.setEstadoCita(rs.getString("estadoCita"));
        cita.setIdPaciente(rs.getInt("idPaciente"));
        cita.setIdOdontologo(rs.getInt("idOdontologo"));

        //poblar objetos Paciente y Odontologo relacionados
        Paciente p = new Paciente();
        p.setIdPaciente(rs.getInt("idPaciente"));
        p.setNombres(rs.getString("paciente_nombres"));
        p.setApellidos(rs.getString("paciente_apellidos"));
        cita.setPaciente(p);

        Odontologo o = new Odontologo();
        o.setIdOdontologo(rs.getInt("idOdontologo"));
        o.setNombres(rs.getString("odonto_nombres"));
        o.setApellidos(rs.getString("odonto_apellidos"));
        cita.setOdontologo(o);

        return cita;
    }

    private void cerrarRecursos(Connection cn, PreparedStatement ps, ResultSet rs) {
         try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (cn != null) MySqlConexion.cerrarConexion(cn);
        } catch (SQLException e) {
            System.err.println("Error al cerrar recursos JDBC: " + e.getMessage());
            e.printStackTrace();
        }
    }
}