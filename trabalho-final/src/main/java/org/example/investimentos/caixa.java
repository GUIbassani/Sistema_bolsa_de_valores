package org.example.investimentos;

import org.example.sistemaDAO.avaliacaoDAO;
import org.example.sistemaDAO.caixaDAO;
import org.example.sistemaDAO.carteiraDAO;
import org.example.sistemaDAO.relatorioDAO;

import javax.swing.*;
import java.sql.SQLException;
import java.util.Date;

public class caixa {
private int id;
private int id_usuario;
private Date data;
private String tipo;
private Double valor;
private double saldo_pos;

    public caixa(int id, int id_usuario, Date data, String tipo, Double valor, double saldo_pos) {
        this.id = id;
        this.id_usuario = id_usuario;
        this.data = data;
        this.tipo = tipo;
        this.valor = valor;
        this.saldo_pos = saldo_pos;
    }

    public caixa()
    {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public double getSaldo_pos() {
        return saldo_pos;
    }

    public void setSaldo_pos(double saldo_pos) {
        this.saldo_pos = saldo_pos;
    }

    public void analisarCompra(int idAtivo, double precoCompra)
            throws SQLException, ClassNotFoundException {

        relatorioDAO dao = new relatorioDAO();
        avaliacaoDAO daoav = new avaliacaoDAO();

        double pmpMercado = dao.fazerPM(idAtivo);


        if (pmpMercado == 0.0) {
            JOptionPane.showMessageDialog(null, "Primeira compra registrada no banco!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        } else if (precoCompra < pmpMercado) {
            JOptionPane.showMessageDialog(null, "essa foi uma boa compra", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            daoav.inserir("boa compra", idAtivo);

        } else {
            JOptionPane.showMessageDialog(null, "nao foi uma boa compra", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            daoav.inserir("compra ruim", idAtivo);
        }
    }


}
