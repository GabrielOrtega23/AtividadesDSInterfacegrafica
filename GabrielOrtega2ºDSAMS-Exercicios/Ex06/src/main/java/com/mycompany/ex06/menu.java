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

public class menu extends JFrame{
    
 //botoes
      JButton celsius, Fahrenheit, Kelvin;
      
 
      //construtor
      public menu(){
      
          Container tela = getContentPane();
          //fundo branco
          tela.setBackground(Color.WHITE);
          setLayout(null);
          
          
          celsius = new JButton ("Celsius");
          Fahrenheit = new JButton ("Fahrenheit");
          Kelvin = new JButton ("Kelvin");
         

          //posições
          celsius.setBounds(100,50,200, 30);
          Fahrenheit.setBounds(100,90,200, 30);
          Kelvin.setBounds(100,130,200, 30);
        
          
         // Adiciona uma ação no botao celsius
         celsius.addActionListener(
         new ActionListener() {
             
             //metodo executado ao apertar o botao
               public void actionPerformed(ActionEvent e){
                   
                    celsius c = new celsius();
                    
                    c.executarc();
               } 
         });
         
        
          Fahrenheit.addActionListener(
         new ActionListener() {
               public void actionPerformed(ActionEvent e){
                    
                  Fahrenheit f = new Fahrenheit();
                  
                   f.executarf();
               } 
         });
        
          Kelvin.addActionListener(
         new ActionListener() {
               public void actionPerformed(ActionEvent e){
                   
                   Kelvin k = new Kelvin();
                  
                   k.executark();
                  
               } 
         });
        
          
         
          tela.add(celsius);
          tela.add(Fahrenheit);
          tela.add(Kelvin);
          
        setSize(400,300);
        setVisible(true);
        setLocationRelativeTo(null);
      }
      
}
