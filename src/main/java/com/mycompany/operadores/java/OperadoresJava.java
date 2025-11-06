/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.operadores.java;

import javax.swing.JOptionPane;

/**
 *
 * @author B17-1-0207-008
 */
public class OperadoresJava {

    public static void main(String[] args) {

int X; 
double Y ;
String Z;
String A;
X=20;
Y =5.5;
int C = 20;
int D = 10;
String usuario= "Macea";
String contrasena= "1234";   



String User1 = JOptionPane.showInputDialog(null, "ingrese su usuario");
        
String Contrasena1 = JOptionPane.showInputDialog(null, "ingrese su contraseña");


if (User1.equals(usuario) && contrasena.equals(Contrasena1))
    
{
 JOptionPane.showMessageDialog(null,"bienvenido señor: " + usuario);  
         
        
}
 else
    
{
    JOptionPane.showMessageDialog(null,"Usuario o Contraseña incorrecta");


}




Z = "Ivan";    
A = "Ivan";
System.out.println (X > Y );

System.out.println (X >= Y );

System.out.println (X <= Y );

System.out.println (X == Y );

System.out.println (X < Y );

System.out.println (A == Z);


System.out.println (D < C && X > Y );

System.out.println (D > C || X > Y);

System.out.println (  );





    }
}