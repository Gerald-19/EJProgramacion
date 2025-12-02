package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Declaramos la variable x y la constante e.
        int x = sc.nextInt();
        final double e = 2.718;
        double operacion = (e+e)+x;
        System.out.println("El resultado es: "+operacion);



    }
}