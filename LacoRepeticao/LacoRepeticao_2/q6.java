package LacoRepeticao_2;
/*Q6
SOMAR VALORES POSITIVOS ATÉ APARECER NEGATIVO – Crie um programa que deverá realizar a
leitura sucessiva de valores numéricos, no final o programa deverá apresentar a soma dos valores, o
número de valores somados e a média. O programa deverá realizar leituras sucessivas de valores
enquanto o usuário estiver fornecendo valores positivos, ou seja, o programa deve parar quando o
usuário fornecer um valor negativo (menor que zero). */
import java.util.Scanner;
public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0, quantidadeNumeros = 0, media, numero;
        do {
            System.out.println("Digite um valor para somar: ");
            numero = sc.nextInt();
            if (numero > 0) {
                quantidadeNumeros += 1;
                soma += numero;
            }

        }while(numero >= 0);
        
        media = soma / quantidadeNumeros;

        System.out.println("A media foi de: " + media);
        System.out.println("A quantidade de numeros foi de: " + quantidadeNumeros);

        sc.close();
    }
    
} 
