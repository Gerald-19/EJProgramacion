import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Longitud de la base: ");
        int base = scanner.nextInt();
        int x = 0;
        for (int a=0; a<base; a++) {
            x++;
            for (int b=1; b<base;b++) {
                System.out.print('o');
            }
            System.out.println();
            scanner.close();
        }
    }
}
