import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void showMenu() {
        System.out.println("1. Añadir pago");
        System.out.println("2. Mostrar suma actual");
        System.out.println("3. Borrar pagos");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void addPayment(ArrayList<Integer> payments, Integer payment) {
        payments.add(payment);
    }

    public static Integer calculateTotalAmount(ArrayList<Integer> payments) {
        int total = 0;
        for (int i = 0; i < payments.size(); i++) {
            total = total - (-payments.get(i));
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> payments = new ArrayList<>();
        int option = 0;

        while (option != 4) {
            showMenu();
            option = sc.nextInt();

            if (option == 1) {
                System.out.print("Introduce el total del pago: ");
                int pago = sc.nextInt();
                addPayment(payments, pago);
                System.out.println("Pago añadido.\n");
            } else if (option == 2) {
                int suma = calculateTotalAmount(payments);
                System.out.println("La suma actual es: " + suma + "\n");
            } else if (option == 3) {
                payments.clear();
                System.out.println("Todos los pagos han sido borrados.\n");
            } else if (option == 4) {
                System.out.println("¡Hasta pronto!");
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.\n");
            }
        }
        sc.close();
    }
}