package org.example;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int respuesta1 = 0;
        int respuesta2 = 0;
        try {
            System.out.print("Introduce dos números: ");
            respuesta1 = input.nextInt();
            respuesta2 = input.nextInt();
        } catch (Exception e) {
            System.out.println("Introduce un numero valido");
            System.exit(0);
        }
        if (respuesta1 % 2 == 0 && respuesta2 % 2 == 0) {
            System.out.println("Son pares");
        }
        if (respuesta1 % 2 != 0 && respuesta2 % 2 != 0) {
            System.out.println("Son impares");
        }
        if (respuesta1 % 2 == 0 && respuesta2 % 2 != 0) {
            System.out.println("Son diferentes");
        }
    }
}
