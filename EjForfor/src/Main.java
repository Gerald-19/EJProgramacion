import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dime el tamaño: ");
        int i = scanner.nextInt();

        for (int n=0; n<i; n++) {
            System.out.println( "Tamaño: " + i);
             for (int m=0; m<i;m++) {
                 System.out.print('o');
             }
            System.out.println();
            scanner.close();
        }
    }
}