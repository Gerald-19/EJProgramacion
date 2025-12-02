import java.util.Scanner;
public class Arrays4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char [] letras = {'h', 'o', 'l', 'a'};
        for (int i = 0; i < letras.length; i++) {
            if (letras[i]  == 'o' || letras[i]  == 'a' ) {
                letras[i] = ('#');
                System.out.print(letras[i]);
            }else System.out.print(letras[i]);

        }
    }
}