import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int n=0; n<7; n++) {
            for (int m=1; m<n;m++) {
                System.out.print('o');
            }
            System.out.println();
            scanner.close();
        }
    }
}
