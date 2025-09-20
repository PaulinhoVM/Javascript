package VetoreMatriz;

import java.util.Scanner;

public class ex2 {

    public static void main(String[] args) {

        try (Scanner t = new Scanner(System.in)) {
            double[] medias = new double[5];
            int opcao;

            do {

                System.out.println(":: Controle de médias ::");
                System.out.println("1 = Carregar médias ");
                System.out.println("2 = Ver médias ");
                System.out.println("3 = Exibir maior médias ");
                System.out.println("4 = sair ");

                System.out.println("=================");
                System.out.println("Escolha uma opcão ");
                System.out.println("=================");
                opcao = t.nextInt();

                if (opcao == 1) {
                    for (int i = 0; i < 5; i++) {

                        System.out.print("Digite as médias: ");
                        medias[i] = t.nextDouble();

                    }
                }

                if (opcao == 2) {
                    for (int i = 0; i < 5; i++) {

                        System.out.println("================================");
                        System.out.println("Posição " + i + " - " + medias[i]);

                    }
                }

                if (opcao == 3) {
                    System.out.println("Localizando a maior média! ");
                    double maiormedia = 0;

                    for (int i = 0; i < 5; i++) {
                        if (medias[i] > maiormedia) {
                            maiormedia = medias[i];

                        }
                    }
                    System.out.println("================================");
                    System.out.println("A maior média é : " + maiormedia);
                    System.out.println("================================");
                }
            } while (opcao != 4);
        }
    }
}
