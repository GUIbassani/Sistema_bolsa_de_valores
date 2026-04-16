package org.example.investimentos;

import java.sql.Date;
import java.time.LocalDate;

public class operacoes {

    private int id;
    private int idUsuario;
    private int idAtivo;
    private String tipoOperacao; // compra/venda
    private int quantidade;
    private double precoUnitario;
    private double taxa;
    private String estado;


    public operacoes(int id, int idUsuario, int idAtivo, String tipoOperacao, int quantidade, double precoUnitario, double taxa, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idAtivo = idAtivo;
        this.tipoOperacao = tipoOperacao;
        this.estado = estado;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.taxa = taxa;

    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdAtivo() {
        return idAtivo;
    }

    public void setIdAtivo(int idAtivo) {
        this.idAtivo = idAtivo;
    }

    public String getTipoOperacao() {
        return tipoOperacao;
    }

    public void setTipoOperacao(String tipoOperacao) {
        this.tipoOperacao = tipoOperacao;
    }
    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }
}