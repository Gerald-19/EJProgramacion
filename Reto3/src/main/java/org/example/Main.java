package org.example;
import java.util.Scanner;
public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Probabilidad de lluvia(entre 0 y 1): ");
        double a = input.nextDouble();
        System.out.println("Temperatura esperada (-10 y 40): ");
        int b = input.nextInt();
        if (a < 0.6 && b < 5) {
            System.out.println("Lleva paraguas y abrígate");
            System.exit(0);
        }if (a < 0.5 && b > 15) {
            System.out.println("No lleves paraguas y lleva ropa fresca");
            System.exit(0);
        }
        if (a > 0.6 && b < 15) {
            System.out.println("Vístete de verano");
            System.exit(0);
        }
    }
}