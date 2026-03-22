/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea14;

import java.util.Scanner;

/**
 *
 * @author ADMINITRADOR 1
 */
public class Tarea14 {


 public static double calcularpromedio(double nota1, double nota2, double nota3) {
        double suma = nota1 + nota2 + nota3;
        return suma / 3;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Ingrese la primera nota: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Ingrese la segunda nota: ");
            double nota2 = scanner.nextDouble();

            System.out.print("Ingrese la tercera nota: ");
            double nota3 = scanner.nextDouble();

            double promedio = calcularpromedio(nota1, nota2, nota3);

            System.out.printf("El promedio de las tres notas es: %.2f%n", promedio);
        }
    }
}


