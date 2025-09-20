package LacoRepeticao_1;
/*Q10
SOMATORA DE FATORIAL – Crie um programa que efetue a leitura de 5 valores inteiros quaisquer
fornecidos pelo usuário, no final o programa deverá apresentar o total do somatório da fatorial de cada
valor lido. */

import java.util.Scanner;
public class q10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int totalSomatorio = 0;
        //le os numeros
        for (int leNumero = 1; leNumero <= 5; leNumero++) {
            System.out.print("Digite o " + leNumero + "º número inteiro: ");
            int valor = teclado.nextInt();
            int fatorial = 1;

            //Faz o fatorial
            for (int i = 1; i <= valor; i++) {
                fatorial *= i; 
            }

            totalSomatorio += fatorial; 
        }

        System.out.println("O somatório dos fatoriais é: " + totalSomatorio);
        teclado.close();
    }
}