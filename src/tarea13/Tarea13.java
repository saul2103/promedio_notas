/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea13;

import java.util.Scanner;

/**
 *
 * @author Saul
 */
public class Tarea13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer= new Scanner(System.in);
        
        System.out.println("Ingrese la primera nota: ");
        double nota1=leer.nextDouble();
        
        System.out.println("Ingrese la segunda nota: ");
        double nota2=leer.nextDouble();
        
        double resultado = calcularPromedio(nota1, nota2);
        
        System.out.println("El promedio de las notas es: " + resultado);
        
    }

    private static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2)/2;
        
    }
    
}
