import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        String[] palabrasSecretas = {"veranonewyork"};

        Random random = new Random();
        String palabraSecreta = palabrasSecretas[random.nextInt(palabrasSecretas.length)];

        int intentosMaximos = 10;
        int intentos = 0;
        boolean adivino = false;

        char[] palabraG = new char[palabraSecreta.length()];
        for (int i = 0; i < palabraG.length; i++) {
            palabraG[i] = '_';
        }

        while (!adivino && intentos < intentosMaximos) {
            System.out.println("Adivina la palabra secreta: ");
            for (char c : palabraG) {
                System.out.print(c + " ");
            }
            System.out.println("\nIngresa una letra: ");
            char letra = sc.next().charAt(0);

            if (palabraSecreta.indexOf(letra) == -1) {
                intentos++;
                System.out.println("Letra incorrecta, intentos restantes: " + (intentosMaximos - intentos));
            } else {
                for (int i = 0; i < palabraSecreta.length(); i++) {
                    if (palabraSecreta.charAt(i) == letra) {
                        palabraG[i] = letra;
                    }
                }
            }

            if (palabraSecreta.equals(String.valueOf(palabraG))) {
                adivino = true;
                System.out.println("Felicidades, adivinaste la palabra secreta: " + palabraSecreta);
            }
        }

        sc.close();
    }
}
