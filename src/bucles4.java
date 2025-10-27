import java.util.Scanner;
import java.time.LocalDate; 

public class bucles4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //  Prompt que s'ha enviat a la IA segons l'enunciat:
        // "Com puc obtenir l’any actual en Java i guardar-lo en una variable de tipus int?"
        //  Resposta de la IA(ChatGPT): utilitza LocalDate.now().getYear();

        int anyActual = LocalDate.now().getYear();

        System.out.print("Introdueix la teva edat: ");
        int edat = input.nextInt();

        int anyNaixement = anyActual - edat;

        System.out.println("En " + anyNaixement + " va néixer");

        for (int i = 1; i < edat; i++) {
            System.out.println("En " + (anyNaixement + i) + " tenia " + i + " anys");
        }

        System.out.println("Edat actual: tens " + edat + " anys");

        input.close();
    }
}
