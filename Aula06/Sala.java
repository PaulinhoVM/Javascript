package Aula06;

import java.util.Scanner;

public class Sala {

    public static void main(String[] args) {

        int n1, n2, contador, acumulador;

        contador = 0;
        acumulador = 0;
        
        Scanner t = new Scanner(System.in);

        System.out.println("Digite 2 numeros !");

        n1 = t.nextInt();
        System.out.println("---");
        n2 = t.nextInt();
        System.out.println("---");
        System.out.println("HORA DA CONTAGEM !");
        System.out.println("---");

        for (int i = n1; i <= n2; i++) {

            if (i % 2 == 0) {
                System.out.println(i + " É PAR");

                contador = contador + 1;
                acumulador = acumulador + i;
            }
        }

        System.out.println("Contagem de pares no intervalo: " + contador);
        System.out.println("A soma dos pares : " + acumulador);

        t.close();

    }

}
