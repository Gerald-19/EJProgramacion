package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1-Duplicar  " +
                "2-Triplicar"
        );
        System.out.println("¿Que opción quieres?");

        try{

            int opcion = input.nextInt();
            System.out.println("¿Que número quieres multiplicar o triplicar?");
            int resultado = input.nextInt();
            if(opcion!=1 && opcion!=2){
                opcion = 1;
            }

            switch (opcion) {
                case 1:
                    System.out.println("Se multiplico y este es el resultado: " + resultado * 2);
                    break;
                case 2:
                    System.out.println("Se triplicó y este es el resultado: " + resultado * 3);
            }
    }catch(Exception e) {
        System.out.println("Introduce un número valido, seleccionando la opción 1");
    }
    }
}