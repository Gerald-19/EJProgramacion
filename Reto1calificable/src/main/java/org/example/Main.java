package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Declaramos la constante pi
        final double pi = 3.14;
        System.out.println("Ingresa el radio: ");
        /*Se pide al usuario que ingrese el radio y se calcula el area */
        int radio = sc.nextInt();
        double area = pi*(radio * radio);
        //Se pide al usuario que introduzca el nombre
        System.out.println("Introduzca su nombre: ");
        String nombre = sc.next();
        int sindecimales= (int)area;
        System.out.println(area);
        System.out.println(sindecimales);
        System.out.println(nombre);
    }
}