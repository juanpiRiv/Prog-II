/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.utn.poo.Modulo1;
import java.util.Scanner;
/**
 *
 * @author juanp
 */
public class Ej9 {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine(); // cambié nextInt() por nextLine()
        System.out.println("Hola, " + nombre);
        scanner.close();
    }
}
