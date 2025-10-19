package com.odontocore.model;

import java.util.Date;

public class ComprobantePago {

    private int idComprobante;
    private Date fechaEmision;
    private double montoTotal;
    private String tipoComprobante;
    private int idCita;

    // Constructor vacío
    public ComprobantePago() {
    }

    // Constructor con campos
    public ComprobantePago(int idComprobante, Date fechaEmision, double montoTotal, String tipoComprobante, int idCita) {
        this.idComprobante = idComprobante;
        this.fechaEmision = fechaEmision;
        this.montoTotal = montoTotal;
        this.tipoComprobante = tipoComprobante;
        this.idCita = idCita;
    }

    // --- Getters y Setters ---

    public int getIdComprobante() {
        return idComprobante;
    }

    public void setIdComprobante(int idComprobante) {
        this.idComprobante = idComprobante;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

}
