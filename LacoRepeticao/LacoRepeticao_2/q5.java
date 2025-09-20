package LacoRepeticao_2;
/*Q5
SOMAR 6 VALORES E MÉDIA – Crie uma aplicação que deverá ler 6 valores, esta aplicação ao final
deverá apresentar a soma dos valores lidos e a média */
import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        int quantidade = 6;

        System.out.println("Digite 6 valores:");
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            soma += sc.nextInt();
        }

        double media = soma / (double) quantidade;
        System.out.println("Soma dos valores: " + soma);
        System.out.println("Média dos valores: " + media);

        sc.close();
    }
}