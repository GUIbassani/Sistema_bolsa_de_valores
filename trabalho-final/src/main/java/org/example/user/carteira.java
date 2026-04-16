package org.example.user;


import org.example.sistemaDAO.ativosDAO;
import org.example.sistemaDAO.carteiraDAO;
import org.example.sistemaDAO.investidorDAO;
import org.example.sistemaDAO.movimentacaoDAO;

import javax.swing.*;
import java.sql.SQLException;
import java.util.Date;

public class carteira {

    private int id_carteira;
    private int id_usuario;
    private int id_ativo;
    private int quantidade;
    private double preco_medio;

    public carteira( int id_usuario, int id_ativo, int quantidade, double preco_medio,int id_carteira) {

        this.id_usuario = id_usuario;
        this.id_ativo = id_ativo;
        this.quantidade = quantidade;
        this.preco_medio = preco_medio;
        this.id_carteira = id_carteira;
    }
    public carteira(){

    }

    public double getPreco_medio() {
        return preco_medio;
    }

    public void setPreco_medio(double preco_medio) {
        this.preco_medio = preco_medio;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId_ativo() {
        return id_ativo;
    }

    public void setId_ativo(int id_ativo) {
        this.id_ativo = id_ativo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void realizarVenda(int id_usuario, int idAtivo,int quantidade, double valor) throws SQLException, ClassNotFoundException {
            Double valorLiquido = valor * quantidade;
            carteiraDAO carteiraDAO = new carteiraDAO();
            carteira carteira = carteiraDAO.consultar(id_usuario);
            investidorDAO investidorDAO = new investidorDAO();
            investidor investidor = investidorDAO.consultar(id_usuario);
            double saldofinal = investidor.getSaldo() + valorLiquido;

            if(carteira.getQuantidade() < 1){
                carteiraDAO.excluirporID(id_usuario,idAtivo);
                return;
            }
            else if(carteira.getQuantidade() < quantidade)
            {
                JOptionPane.showMessageDialog(null, "quantidade de ativos acima do que possui na carteira.\n" + "voce nao pode vender esse ativo ", "Erro de Validação", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                movimentacaoDAO movimentacaoDAO = new movimentacaoDAO();
                movimentacaoDAO.registrarVenda(valorLiquido, id_usuario,saldofinal);
                carteiraDAO.quantidade_vendida(quantidade,idAtivo,id_usuario);
                JOptionPane.showMessageDialog(null, "venda registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"erro ao cadastrar");
            }


    }

}
