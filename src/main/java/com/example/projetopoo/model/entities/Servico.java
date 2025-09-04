package com.example.projetopoo.model.entities;

import java.util.Objects;

public class Servico {
    private int idServico;
    private String nomeServico;
    private String descricao;
    private double valorBase;

    public int getIdServico() {
        return idServico;
    }
    public void setIdServico(int idServico) {
        this.idServico = idServico;
    }
    public String getNomeServico() {
        return nomeServico;
    }
    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public double getValorBase() {
        return valorBase;
    }
    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Servico servico = (Servico) o;
        return idServico == servico.idServico && Double.compare(valorBase, servico.valorBase) == 0 && Objects.equals(nomeServico, servico.nomeServico) && Objects.equals(descricao, servico.descricao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idServico, nomeServico, descricao, valorBase);
    }

    @Override
    public String toString() {
        return "Servico{" +
                "idServico=" + idServico +
                ", nomeServico='" + nomeServico + '\'' +
                ", descricao='" + descricao + '\'' +
                ", valorBase=" + valorBase +
                '}';
    }
}
