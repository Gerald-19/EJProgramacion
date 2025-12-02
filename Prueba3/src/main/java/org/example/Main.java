package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Declaramos la variable x y a para mostrar por pantalla el resultado con decimales y sin.
        System.out.println("Introduce un número decimal: ");
        double x = sc.nextDouble();
        int a = (int)x;
        System.out.println(x);
        System.out.println(a);



    }
}
