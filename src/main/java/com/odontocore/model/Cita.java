package com.odontocore.model;

import java.util.Date;

public class Cita {

    private int idCita;
    private Date fechaHora;
    private String estadoCita;
    private int idPaciente;
    private int idOdontologo;
    private int idServicio;
    
    private String nombreServicio;
    private double precioServicio;

    //objetos para mostrar información relacionada en las vistas
    private Paciente paciente;
    private Odontologo odontologo;
   
    private Servicio servicio;

    public Cita() {
    }

    //constructor 
    public Cita(int idCita, Date fechaHora, String estadoCita, int idPaciente, int idOdontologo, int idServicio) {
        this.idCita = idCita;
        this.fechaHora = fechaHora;
        this.estadoCita = estadoCita;
        this.idPaciente = idPaciente;
        this.idOdontologo = idOdontologo;
        this.setIdServicio(idServicio);
    }

    

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstadoCita() {
        return estadoCita;
    }

    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdOdontologo() {
        return idOdontologo;
    }

    public void setIdOdontologo(int idOdontologo) {
        this.idOdontologo = idOdontologo;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Odontologo getOdontologo() {
        return odontologo;
    }

    public void setOdontologo(Odontologo odontologo) {
        this.odontologo = odontologo;
    }

	public Servicio getServicio() {
		return servicio;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}

	public int getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(int idServicio) {
		this.idServicio = idServicio;
	}
	
	public String getNombreServicio() { return nombreServicio; }
	public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }

	public double getPrecioServicio() { return precioServicio; }
	public void setPrecioServicio(double precioServicio) { this.precioServicio = precioServicio; }
    
}
