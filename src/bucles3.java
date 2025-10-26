import java.util.Scanner;

public class bucles3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String frase = "The ancient dragon guarded a treasure hidden deep within the misty mountains,\n" +
                        "where only the bravest dared to go. Legends whispered that its golden scales could\n" +
                        "blind a man, and that the echo of its roar could shake the very stones of the valley";
        System.out.println("Frase analitzada: ");
        String entrada = input.nextLine();
        while(entrada.length()==0){
            System.out.print(" No has introduït res. Escriu una lletra: ");
            entrada = input.nextLine();
        }
       char lletra = entrada.charAt(0);
       
       frase = frase.toLowerCase();
       lletra = Character.toLowerCase(lletra);
       
       int contador = 0;
       for(int i = 0; i< frase.length(); i++){
           if (frase.charAt(i) == lletra){
               contador++;
           }
       }
       
       System.out.println("El caràcter '" + lletra + "' apareix " + contador + " vegades a la frase.");
       input.close();

             
    }
}
