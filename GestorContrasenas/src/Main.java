import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void showMenu() {
        System.out.println("1. Añadir contraseña");
        System.out.println("2. Borrar contraseña");
        System.out.println("3. Modificar contraseña");
        System.out.println("4. Mostrar contraseña");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void addPassword(HashMap<String, String> passwords, String url, String password) {
        if (passwords.containsKey(url)) {
            System.out.println("La url ya existe y no se puede añadir.");
        } else {
            passwords.put(url, password);
            System.out.println("Contraseña añadida correctamente.");
        }
    }

    public static void removePassword(HashMap<String, String> passwords, String url) {
        if (passwords.containsKey(url)) {
            passwords.remove(url);
            System.out.println("Contraseña borrada correctamente.");
        } else {
            System.out.println("La url no existe y no se puede borrar.");
        }
    }

    public static void modifyPassword(HashMap<String, String> passwords, String url, String password) {
        if (passwords.containsKey(url)) {
            passwords.put(url, password);
            System.out.println("Contraseña modificada correctamente.");
        } else {
            System.out.println("La url no existe y no se puede modificar.");
        }
    }

    public static void showPassword(HashMap<String, String> passwords, String url) {
        if (passwords.containsKey(url)) {
            System.out.println("La contraseña de " + url + " es: " + passwords.get(url));
        } else {
            System.out.println("La url no existe.");
        }
    }

    public static boolean doesThisUrlExist(HashMap<String, String> passwords, String url) {
        if (passwords.containsKey(url)) {
            return true;
        } else {
            System.out.println("La url no existe.");
            return false;
        }
    }

     static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> passwords = new HashMap<>();
        int opcion;

        do {
            showMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1:
                    System.out.print("Introduce la url: ");
                    String nuevaUrl = sc.nextLine();
                    System.out.print("Introduce la contraseña: ");
                    String nuevaPass = sc.nextLine();
                    addPassword(passwords, nuevaUrl, nuevaPass);
                    break;
                case 2:
                    System.out.print("Introduce la url a borrar: ");
                    String borrarUrl = sc.nextLine();
                    removePassword(passwords, borrarUrl);
                    break;
                case 3:
                    System.out.print("Introduce la url a modificar: ");
                    String modifUrl = sc.nextLine();
                    if (doesThisUrlExist(passwords, modifUrl)) {
                        System.out.print("Introduce la nueva contraseña: ");
                        String passModif = sc.nextLine();
                        modifyPassword(passwords, modifUrl, passModif);
                    }
                    break;
                case 4:
                    System.out.print("Introduce la url para mostrar la contraseña: ");
                    String mostrarUrl = sc.nextLine();
                    showPassword(passwords, mostrarUrl);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, inténtalo de nuevo.");
            }
        } while (opcion != 5);
    }
}
