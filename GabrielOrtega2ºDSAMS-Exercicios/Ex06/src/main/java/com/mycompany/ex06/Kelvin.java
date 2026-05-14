/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex06;

/**
 *
 * @author gabrielortega
 */
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Kelvin extends JFrame {
     //label
   JLabel rotulo1, resultado1, resultado2;
    //textfields
    JTextField texto1;
     //botao
    JButton Calcular;
     public void executark(){
         Container tela = getContentPane();
        //fundo branco
        tela.setBackground(Color.WHITE);
        setLayout(null);
        
        rotulo1= new JLabel ("Kelvin: ");
        
        texto1 = new JTextField(5);
        
        resultado1 = new JLabel ("");
        resultado2 = new JLabel ("");
         Calcular = new JButton ("Calcular");
         
         // define posições
        rotulo1.setBounds(30,20,100,20);
        texto1.setBounds(120,20,200,20);
        
        
        resultado1.setBounds(50,60,200, 20);
        resultado2.setBounds(50,80,200, 20);
        
        Calcular.setBounds(150, 120, 80, 20);
        
       
          //adiciona uma ação ao botao
          Calcular.addActionListener(
         new ActionListener() {
             //metodo executado quando o botao é clicado
             public void actionPerformed(ActionEvent e){
                 //cria variaveis double
                 double numero1, celsius, fahrenheit;
                 
                 //pega o texto digitado em texto1 e texto2, e converte em double
                numero1 = Double.parseDouble(texto1.getText());
                
                celsius =  numero1 - 273.15;
                fahrenheit = (9.0 / 5.0) * (numero1 - 273.15) + 32;
        
                 resultado1.setVisible(true);
                 resultado1.setText("Em Celsius:  " +celsius);
                 resultado2.setVisible(true);
                 resultado2.setText("Em fahrenehti:  " +fahrenheit);
                 
                 
             }
         }
        );
        resultado1.setVisible(false);
        resultado2.setVisible(false);
         
        tela.add(rotulo1);
        tela.add(resultado2);
        tela.add(resultado1);
        tela.add(texto1);
        tela.add(Calcular);
        
        setSize(400,250);
        setVisible(true);
        setLocationRelativeTo(null);
    }
}
