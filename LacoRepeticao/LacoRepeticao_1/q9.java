package LacoRepeticao_1;
/*Q9
FATORIAL – Crie uma aplicação que deverá solicitar do usuário um valor inteiro qualquer, com base no
valor fornecido calcule o fatorial e apresente o resultado do fatorial do valor fornecido */

import java.util.Scanner;
public class q9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int valorEscolhido = teclado.nextInt();
        int resultado = 1;

        for (int i = 1; i <= valorEscolhido; i++){
            resultado *= i;
        }
        System.out.println("O fatorial de " + valorEscolhido + " é " + resultado);
        teclado.close();
    }
}
