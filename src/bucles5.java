import java.util.Scanner;

public class bucles5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcio;

        do {
            System.out.println("     MENÚ D'EXERCICIS RA3-PR2");
            System.out.println("1. Taules de multiplicar");
            System.out.println("2. Sortir");
            System.out.print("Escull una opció (1-2): ");
            opcio = input.nextInt();
            System.out.println();

            switch (opcio) {
                case 1:
                    //  taules de multiplicar
                    System.out.println("*** MULTIPLICACIONS ***");
                    System.out.print("Introdueix un número: ");
                    int num = input.nextInt();

                    
                    for (int i = 1; i <= num; i++) {
                        for (int j = 1; j <= 4; j++) {
                            System.out.print((i * j) + " ");
                        }
                        System.out.println(); // salt de línia
                    }
                    break;

                case 2:
                    // Sortir del programa
                    System.out.println("Has sortit del programa");
                    break;

                default:
                    System.out.println("Opció no vàlida. Torna-ho a intentar.");
            }

        } while (opcio != 2); //  es repeteix fins que l’usuari esculli “Sortir”

        input.close();
    }
}
