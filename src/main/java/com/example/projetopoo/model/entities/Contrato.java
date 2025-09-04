package com.example.projetopoo.model.entities;

import java.sql.Date;
import java.util.Objects;

public class Contrato { private int idContrato;
    private int idCliente;
    private Date dataInicio;
    private Date dataFim;
    private String status;

    public int getIdContrato() {
        return idContrato;
    }
    public void setIdContrato(int idContrato) {
        this.idContrato = idContrato;
    }
    public int getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    public Date getDataInicio() {
        return dataInicio;
    }
    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }
    public Date getDataFim() {
        return dataFim;
    }
    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contrato contrato = (Contrato) o;
        return idContrato == contrato.idContrato && idCliente == contrato.idCliente && Objects.equals(dataInicio, contrato.dataInicio) && Objects.equals(dataFim, contrato.dataFim) && Objects.equals(status, contrato.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idContrato, idCliente, dataInicio, dataFim, status);
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "idContrato=" + idContrato +
                ", idCliente=" + idCliente +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                ", status='" + status + '\'' +
                '}';
    }
}

