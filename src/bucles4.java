import java.util.Scanner;
import java.time.LocalDate; // 📅 Serveix per obtenir l’any actual

public class bucles4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //  Prompt que s'ha enviat a la IA segons l'enunciat:
        // "Com puc obtenir l’any actual en Java i guardar-lo en una variable de tipus int?"
        //  Resposta de la IA(ChatGPT): utilitza LocalDate.now().getYear();

        //  Obtenir automàticament l'any actual
        int anyActual = LocalDate.now().getYear();

        //  Demanar a l’usuari la seva edat
        System.out.print("Introdueix la teva edat: ");
        int edat = input.nextInt();

        //  Calcular l'any de naixement
        int anyNaixement = anyActual - edat;

        //  Mostrar el primer missatge
        System.out.println("\nEn " + anyNaixement + " va néixer");

        //  Bucle per mostrar cada any i l’edat corresponent
        for (int i = 1; i < edat; i++) {
            System.out.println("En " + (anyNaixement + i) + " tenia " + i + " anys");
        }

        //  Missatge final
        System.out.println("Edat actual: tens " + edat + " anys");

        input.close();
    }
}
