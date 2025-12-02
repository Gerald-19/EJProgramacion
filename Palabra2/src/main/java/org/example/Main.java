package org.example;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> palabras = new ArrayList<>();
        palabras.add("java");
        palabras.add("programa");
        palabras.add("teclado");
        palabras.add("raton");
        palabras.add("monitor");

        Scanner scanner = new Scanner(System.in);


        Random random = new Random();
        int index = random.nextInt(palabras.size());
        String palabraSeleccionada = palabras.get(index);


        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce una letra para darte una pista: ");
            String letra = scanner.nextLine();

            if (palabraSeleccionada.contains(letra)) {
                System.out.println("La letra " + letra + " está en la palabra.");
            } else {
                System.out.println("La letra " + letra + " no está en la palabra.");
            }
        }




    }
}
