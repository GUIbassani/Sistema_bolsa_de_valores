package org.example.investimentos;
import java.util.ArrayList;
import java.util.Date;

import org.example.user.carteira;

public class historico_provento {

    private int id;
    private int id_usuario;
    private int id_provento;
    private int quantidade_detida;
    private double valor_recebido;
    private Date data_credito;

    public historico_provento(int id, int id_provento, int quantidade_detida, double valor_recebido, Date data_credito, int id_usuario) {
        this.id = id;
        this.id_provento = id_provento;
        this.quantidade_detida = quantidade_detida;
        this.valor_recebido = valor_recebido;
        this.data_credito = data_credito;
        this.id_usuario = id_usuario;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_provento() {
        return id_provento;
    }

    public void setId_provento(int id_provento) {
        this.id_provento = id_provento;
    }

    public int getQuantidade_detida() {
        return quantidade_detida;
    }

    public void setQuantidade_detida(int quantidade_detida) {
        this.quantidade_detida = quantidade_detida;
    }

    public double getValor_recebido() {
        return valor_recebido;
    }

    public void setValor_recebido(double valor_recebido) {
        this.valor_recebido = valor_recebido;
    }

    public Date getData_credito() {
        return data_credito;
    }

    public void setData_credito(Date data_credito) {
        this.data_credito = data_credito;
    }
}
