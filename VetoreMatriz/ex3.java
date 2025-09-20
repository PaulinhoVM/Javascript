package VetoreMatriz;

import java.util.Scanner;

public class ex3 {

    public static void main(String[] args) {

        try (Scanner t = new Scanner(System.in)) {
            double[] mensalidades = new double[5];
            int contador = 0;
            double menor, media = 0;



            for (int i = 0;i < 5; i++){

                System.out.println("Digite 5 mensalidaes: ");
                mensalidades[i] = t.nextDouble();

            }

        }
    }
}
