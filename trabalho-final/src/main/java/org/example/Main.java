package org.example;

import org.example.sistemaDAO.investidorDAO;
import org.example.user.investidor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Console;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    static  void main()
    {


        JFrame primeiroapp = new JFrame("primeiroapp");

        JButton botao = new JButton("Cadastrar");
        botao.setBounds(510, 350, 150, 50);
        botao.setBackground(Color.BLUE);
        botao.setForeground(Color.RED);

        JLabel lable = new JLabel("sistéma de login");
        lable.setBounds(500, 20, 200, 100);
        lable.setFont(new Font("Arial",Font.BOLD,24));

        JLabel espacoN = new JLabel("Nome");
        espacoN.setBounds(400, 70, 200, 100);
        espacoN.setFont(new Font("Arial",Font.BOLD,24));

        JLabel espacoE = new JLabel("Email");
        espacoE.setBounds(400, 120, 200, 100);
        espacoE.setFont(new Font("Arial",Font.BOLD,24));

        JLabel espacoL = new JLabel("Login");
        espacoL.setBounds(400, 175, 200, 100);
        espacoL.setFont(new Font("Arial",Font.BOLD,24));

        JLabel espacoS = new JLabel("Senha");
        espacoS.setBounds(400, 220, 200, 100);
        espacoS.setFont(new Font("Arial",Font.PLAIN,20));


        JTextField nome = new JTextField("n");
        nome.setBounds(500, 300, 200, 50);
        nome.setFont(new Font("Arial",Font.BOLD,24));


        JTextField senha2 = new JTextField("n");
        senha2.setBounds(500, 100, 200, 50);
        senha2.setFont(new Font("Arial",Font.BOLD,24));


        JTextField email = new JTextField("e");
        email.setBounds(500, 150, 200, 50);
        email.setFont(new Font("Arial",Font.BOLD,24));


        JTextField login = new JTextField("login");
        login.setBounds(500, 200, 200, 50);
        login.setFont(new Font("Arial",Font.BOLD,24));


        JPasswordField senha = new JPasswordField("senha");
        senha.setBounds(500, 250, 200, 50);
        senha.setFont(new Font("Arial",Font.BOLD,24));





        primeiroapp.add(botao);
        primeiroapp.add(nome);
        primeiroapp.add(lable);
        primeiroapp.add(login);
        primeiroapp.add(senha);
        primeiroapp.add(email);
        primeiroapp.add(espacoN);
        primeiroapp.add(espacoE);
        primeiroapp.add(espacoL);
        primeiroapp.add(espacoS);


        primeiroapp.setSize(1000, 1000);
        primeiroapp.setLayout(null);
        primeiroapp.setVisible(true);


    }
}
