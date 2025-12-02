import java.util.HashSet;
import java.util.Scanner;

public class Main {

    public static void showMenu() {
        System.out.println("1. Añadir elemento");
        System.out.println("2. Borrar elemento");
        System.out.println("3. Mostrar elementos");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void addItem(HashSet<String> items, String item) {
        if (items.contains(item)) {
            System.out.println("El elemento ya existe y no se puede añadir.");
        } else {
            items.add(item);
            System.out.println("Elemento añadido correctamente.");
        }
    }

    public static void removeItem(HashSet<String> items, String item) {
        if (items.contains(item)) {
            items.remove(item);
            System.out.println("Elemento borrado correctamente.");
        } else {
            System.out.println("El elemento no existe y no se puede borrar.");
        }
    }

    public static void showItems(HashSet<String> items) {
        System.out.println("Elementos en la lista:");
        for (String item : items) {
            System.out.println("- " + item);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> items = new HashSet<String>();
        int opcion;

        do {
            showMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1:
                    System.out.print("Introduce el elemento a añadir: ");
                    String nuevo = sc.nextLine();
                    addItem(items, nuevo);
                    break;
                case 2:
                    System.out.print("Introduce el elemento a borrar: ");
                    String borrar = sc.nextLine();
                    removeItem(items, borrar);
                    break;
                case 3:
                    showItems(items);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, inténtalo de nuevo.");
            }
        } while (opcion != 4);
    }
}
