/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex01;

/**
 *
 * @author gabrielortega
 */
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class media extends JFrame{
     //label
   JLabel rotulo1, rotulo2, rotulo3, rotulo4, resultado1;
    //textfields
    JTextField texto1, texto2, texto3, texto4;
     //botao
    JButton Media;
    
    public media(){
        
        Container tela = getContentPane();
        //fundo branco
        tela.setBackground(Color.WHITE);
        setLayout(null);
        
         rotulo1= new JLabel ("1º número: ");
        rotulo2 = new JLabel ("2º número: ");
        rotulo3= new JLabel ("3º número: ");
        rotulo4 = new JLabel ("4º número: ");
        
        texto1 = new JTextField(5);
        texto2 = new JTextField(5);
        texto3 = new JTextField(5);
        texto4 = new JTextField(5);
        resultado1 = new JLabel ("");
         Media = new JButton ("Media");
         // define posições
        rotulo1.setBounds(50,20,100,20);
        rotulo2.setBounds(50,60,100,20);
        rotulo3.setBounds(50,100,100,20);
        rotulo4.setBounds(50,140,100,20);
        
        texto1.setBounds(120,20,200,20);
        texto2.setBounds(120,60,200,20);
        texto3.setBounds(120,100,200,20);
        texto4.setBounds(120,140,200,20);
        
        resultado1.setBounds(50,180,200, 20);
        Media.setBounds(150, 200, 80, 20);
        
         
          Media.addActionListener(
         new ActionListener() {
             //metodo executado quando o botao é clicado
             public void actionPerformed(ActionEvent e){
                 //cria variaveis double
                 double numero1, numero2,numero3, numero4, media;
                 media = 0;
                
                 //pega o texto digitado em texto1 e texto2, e converte em double
                numero1 = Double.parseDouble(texto1.getText());
                numero2 = Double.parseDouble(texto2.getText());
                numero3 = Double.parseDouble(texto3.getText());
                numero4 = Double.parseDouble(texto4.getText());
                
                   // faz a operação
                 media = (numero1 + numero2 + numero3 + numero4) /4;
                 resultado1.setVisible(true);
                 resultado1.setText("A media é " +media);
                 
                 
             }
         }
        );
        resultado1.setVisible(false);
         
        tela.add(rotulo1);
        tela.add(rotulo2);
        tela.add(rotulo3);
        tela.add(rotulo4);
        tela.add(resultado1);
        tela.add(texto1);
        tela.add(texto2);
        tela.add(texto3);
        tela.add(texto4);
        tela.add(Media);
        
        setSize(400,250);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    }

