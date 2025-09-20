package LacoRepeticao_2;

/*Q4
SOMAR 5 FATORIAIS – Crie um programa que efetua a leitura de 5 valores numéricos inteiros
informados pelo usuário, no final o programa deverá apresentar a soma dos fatoriais de cada um dos
valores informados pelo usuário. */
import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int somaTudo = 0;
        int[] numeros = new int[5];

       
        for (int i = 0; i < 5; i++) { 
            System.out.print("Digite o valor para a posição " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        
        for (int j = 0; j < 5; j++) { 
            int resultadoFatorial = 1;

            for (int fatorial = numeros[j]; fatorial > 0; fatorial--) {
                resultadoFatorial *= fatorial;
            }

            somaTudo += resultadoFatorial;
            System.out.println("O fatorial do número " + numeros[j] + " é: " + resultadoFatorial +
                               " | Soma atual: " + somaTudo);
        }

        System.out.println("\nSoma total de todos os fatoriais: " + somaTudo);
        sc.close();
    }
}

