package org.example.investimentos;

import org.example.sistemaDAO.ativosDAO;
import org.example.sistemaDAO.carteiraDAO;
import org.example.sistemaDAO.investidorDAO;
import org.example.sistemaDAO.movimentacaoDAO;
import org.example.user.investidor;

import javax.swing.*;
import java.sql.SQLException;

public class ativos {
   private int id;
   private String ticker;
   private String tipo;
   private String segmento;
   private int quantidade;
   private String estado;
   private Double preco;
   private int taxa;
    public ativos(int id, String ticker, String tipo, String segmento, int quantidade, String estado,double preco, int taxa) {
        this.id = id;
        this.ticker = ticker;
        this.tipo = tipo;
        this.segmento = segmento;
        this.quantidade = quantidade;
        this.estado = estado;
        this.preco = preco;
        this.taxa = taxa;
    }

    public ativos() {

    }

    public int getTaxa() {
        return taxa;
    }

    public void setTaxa(int taxa) {
        this.taxa = taxa;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    public static void realizarCompra(int idUsuario, int idAtivo, int quantidade, double preco, int taxa) throws SQLException, ClassNotFoundException{

        investidorDAO investidorDAO = new investidorDAO();
        ativosDAO ativosDAO = new ativosDAO();
        ativos ativo = ativosDAO.consultar(idAtivo);
        investidor investi = investidorDAO.consultar(idUsuario);

        double valor_liquido = ativo.getPreco() * quantidade;

        if (investi.getSaldo() <= preco) {
            JOptionPane.showMessageDialog(null, "saldo insuficiente ", "Erro de Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (ativo.getQuantidade() < quantidade)
        {
            JOptionPane.showMessageDialog(null, "limite de quantidade ultrapassada ", "Erro de Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (ativo.getEstado().equals("desativado"))
        {
            JOptionPane.showMessageDialog(null, "esse ativo esta desativado ou nao pode ser comprado", "Erro de Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            movimentacaoDAO dao = new movimentacaoDAO();
            dao.addCompraCarteira(idUsuario, idAtivo, quantidade, preco);
            ativosDAO.Quantidade_comprada(quantidade, idAtivo);
            JOptionPane.showMessageDialog(null, "Compra registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            dao.compraefetuada(valor_liquido,idUsuario);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: A quantidade e o preço devem ser números válidos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Erro ao registrar compra no banco de dados: " + e.getMessage(), "Erro de BD", JOptionPane.ERROR_MESSAGE);
        }
    }


}



