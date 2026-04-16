package org.example.investimentos;


import java.util.Date;

public class Provento {

    private int id;
    private int id_ativo;
    private String tipo;
    private double valor_cota;
    private Date data_pagamento;
    private String status_pagamento;

    public Provento(int id, int id_ativo, String tipo, double valor_cota, Date data_pagamento, String status_pagamento) {
        this.id = id;
        this.id_ativo = id_ativo;
        this.tipo = tipo;
        this.valor_cota = valor_cota;
        this.data_pagamento = data_pagamento;
        this.status_pagamento = status_pagamento;

    }

    public String getStatus_pagamento() {
        return status_pagamento;
    }

    public void setStatus_pagamento(String status_pagamento) {
        this.status_pagamento = status_pagamento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_ativo() {
        return id_ativo;
    }

    public void setId_ativo(int id_ativo) {
        this.id_ativo = id_ativo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor_cota() {
        return valor_cota;
    }

    public void setValor_cota(double valor_cota) {
        this.valor_cota = valor_cota;
    }

    public Date getData_pagamento() {
        return data_pagamento;
    }

    public void setData_pagamento(Date data_pagamento) {
        this.data_pagamento = data_pagamento;
    }
}
