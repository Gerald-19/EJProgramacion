package org.example;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingresa dos números: ");
        try{
            int a = input.nextInt();
            int b = input.nextInt();
            if (a % b == 0) {
                System.out.println("Son multiples entre si ");
            }else{
                System.out.println("No son multiples entre si ");
            }
        }catch(Exception e){
           System.out.println("Introduce un número valido ");
        }
    }
}