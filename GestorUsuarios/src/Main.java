import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void showMenu() {
        System.out.println("------ Gestor de usuarios ------");
        System.out.println("1. Añadir usuario");
        System.out.println("2. Borrar usuario");
        System.out.println("3. Modificar usuario");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void addUser(HashMap<String, String> users, String user, String password) {
        if (users.containsKey(user)) {
            System.out.println("El usuario ya existe y no se puede añadir.");
        } else {
            users.put(user, password);
            System.out.println("Usuario añadido correctamente.");
        }
    }

    public static void removeUser(HashMap<String, String> users, String user) {
        if (users.containsKey(user)) {
            users.remove(user);
            System.out.println("Usuario borrado correctamente.");
        } else {
            System.out.println("El usuario no existe y no se puede borrar.");
        }
    }

    public static void modifyUser(HashMap<String, String> users, String user, String password) {
        if (users.containsKey(user)) {
            users.put(user, password);
            System.out.println("Contraseña modificada correctamente.");
        } else {
            System.out.println("El usuario no existe y no se puede modificar.");
        }
    }

    public static boolean doesThisUserExist(HashMap<String, String> users, String user) {
        if (users.containsKey(user)) {
            return true;
        } else {
            System.out.println("El usuario no existe.");
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> users = new HashMap<String, String>();
        int opcion;

        do {
            showMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1:
                    System.out.print("Introduce el usuario a añadir: ");
                    String nuevo = sc.nextLine();
                    System.out.print("Introduce la contraseña: ");
                    String passNuevo = sc.nextLine();
                    addUser(users, nuevo, passNuevo);
                    break;
                case 2:
                    System.out.print("Introduce el usuario a borrar: ");
                    String borrar = sc.nextLine();
                    removeUser(users, borrar);
                    break;
                case 3:
                    System.out.print("Introduce el usuario a modificar: ");
                    String modif = sc.nextLine();
                    if (doesThisUserExist(users, modif)) {
                        System.out.print("Introduce la nueva contraseña: ");
                        String nuevaPass = sc.nextLine();
                        modifyUser(users, modif, nuevaPass);
                    }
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
