package VetoreMatriz;

import java.util.Scanner;

public class ex1 {
    
    public static void main(String[] args) {

        try(Scanner t = new Scanner(System.in)){

        double[] medias = new double[5];
        

        for (int i = 0; i < 5; i++) {

          

            System.out.print("Digite as médias: ");
            medias[i] = t.nextDouble();

        }

        for (int i = 0; i < 5; i++) {

             System.out.println("================================");
             System.out.println("Posição " + i + " - " + medias[i]);

        }

        System.out.println("Localizando a maior média! ");
        double maiormedia = 0;

        for (int i = 0; i < 5; i++) 
        {
            if(medias[i] > maiormedia){
                maiormedia = medias[i];

            }
        }
            System.out.println("================================");
            System.out.println("A maior média é : "+ maiormedia);
            
        
        }
    }
}
