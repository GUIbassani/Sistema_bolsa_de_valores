package org.example.user;

public class investidor extends usuario {
    private int id_carteira;
    private double saldo;



    public investidor(int id, String login, String email, String senha, String estado, String tipo_usuario,double saldo) {
        super(id, login,email, senha, tipo_usuario, estado);
        this.saldo=saldo;

    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getId_carteira() {
        return id_carteira;
    }

    public void setId_carteira(int id_carteira) {
        this.id_carteira = id_carteira;
    }

}



