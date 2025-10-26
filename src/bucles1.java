

import java.util.Scanner;

public class bucles1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int any1, any2;
        System.out.println("Escriu el primer any: ");
        any1 = input.nextInt();
        
        System.out.println("Escriu el segon any: ");
        any2 = input.nextInt();
        
        // Si primer any és més gran que el segon, s'intercanvia
        if(any1>any2){
            int aux = any1;
            any1 = any2;
            any2 = aux;
        }
        System.out.println("Anys de traspàs entre " + any1 + " i " + any2 + ":");
        for(int i = any1; i<= any2; i++){
            
            // Condició per saber si un any és de traspàs
            if ((i % 4 == 0) && ((i % 100 != 0) || (i % 400 == 0))){
                System.out.println(i);
            }
        }
        input.close();
    }
    
}
