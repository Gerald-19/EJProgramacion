import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] numeros = {{1, 2, 3},{4, 5, 6},{7, 8, 9}
        };
        System.out.println("Ejercicio 1: ");
        for (int[] fila : numeros) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}