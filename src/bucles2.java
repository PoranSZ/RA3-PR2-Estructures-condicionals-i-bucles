import java.util.Scanner;

public class bucles2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //  Constants de preus i descomptes
        final double PREU_NORMAL = 7.0;
        final double DESCOMPTE_ESTUDIANT = 0.25;
        final double DESCOMPTE_JUBILAT = 0.30;

        // Variables
        int total, estudiants, jubilats;
        double preu_normals, preu_estudiants, preu_jubilats, preu_total;
        boolean dadesCorrectes;

        System.out.println(" ENTRADES DE MUSEU ");
        // Bucle dowhile per repetir fins que les dades siguin vàlides
        do {
            dadesCorrectes = true; // suposem que són correctes

            // Demanem dades
            System.out.print("Indica el total d'entrades de la compra: ");
            total = input.nextInt();

            System.out.print("Indica quantes són per estudiants: ");
            estudiants = input.nextInt();

            System.out.print("Indica quantes són per a jubilats: ");
            jubilats = input.nextInt();

            // Validacions
            if (total <= 0) {
                System.out.println(" Error: el total d'entrades ha de ser major que 0.");
                dadesCorrectes = false;
            } else if (estudiants < 0 || jubilats < 0) {
                System.out.println(" Error: no pots introduir nombres negatius.");
                dadesCorrectes = false;
            } else if (estudiants + jubilats > total) {
                System.out.println(" Error: la suma d’estudiants i jubilats supera el total!");
                dadesCorrectes = false;
            }

        } while (!dadesCorrectes); //  Repetir mentre hi hagi error

        // Càlculs un cop les dades són correctes
        int normals = total - estudiants - jubilats;

        preu_normals = normals * PREU_NORMAL;
        preu_estudiants = estudiants * PREU_NORMAL * (1 - DESCOMPTE_ESTUDIANT);
        preu_jubilats = jubilats * PREU_NORMAL * (1 - DESCOMPTE_JUBILAT);
        preu_total = preu_normals + preu_estudiants + preu_jubilats;

        //  Mostrar resum final
        System.out.println("-----  RESUM DE LA COMPRA  -----");
        System.out.println("Entrades totals: " + total);
        System.out.println("Entrades normals: " + normals);
        System.out.println("Entrades estudiants (25% desc): " + estudiants);
        System.out.println("Entrades jubilats (30% desc): " + jubilats);
        System.out.printf(" Preu final: %.2f €%n", preu_total);
        System.out.println("=====================================");
        System.out.println(" Operació completada correctament!");

        input.close();
    }
}
