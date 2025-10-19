package com.odontocore.interfaces;

import com.odontocore.model.ComprobantePago;
import java.util.List;


public interface ComprobantePagoDAO {

    public int registrar(ComprobantePago comprobante);
    public ComprobantePago buscarPorId(int idComprobante);
    public List<ComprobantePago> buscarPorCita(int idCita);
    public List<ComprobantePago> listar();


}