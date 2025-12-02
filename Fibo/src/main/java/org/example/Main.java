package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("¿Cuántos números de Fibonacci quieres mostrar? ");

            int n = scanner.nextInt();
            int a = 0;
            int b = 1;
            int c;

            while (n<=2) {
                System.out.println("Debe tener mínimo 2 números:");
                n = scanner.nextInt();
            }

            System.out.print(a + " " + b + " ");
            for (int i = 2; i < n; i++) {
                c = a + b;
                System.out.print(c + " ");
                a = b;
                b = c;
            }
            System.out.println();
    }
}