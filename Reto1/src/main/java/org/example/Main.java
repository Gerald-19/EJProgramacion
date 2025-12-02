package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingresa una letra ");
        char a = input.next().charAt(0);
        if (a >= 'A' && a <= 'Z' || a >= 'a' && a <= 'z') {
            if (a >= 'A' && a <= 'Z') {
                System.out.println("Es una mayuscula");
            }else{
                System.out.println("Es una minuscula");
            }
        }
    }
}