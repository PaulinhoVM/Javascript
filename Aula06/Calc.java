package Aula06;
import java.util.Scanner;

public class Calc {
    public static void main(String[] args) {
        double v1, v2;
        String operacao = "";
        Scanner t = new Scanner(System.in);

        while (!operacao.equals("fechar")) { // Comparação correta de strings
            
            System.out.println("Digite dois valores: ");
            v1 = t.nextDouble();
            v2 = t.nextDouble();
            t.nextLine(); // Limpar o buffer após nextDouble()
            
            System.out.println("Escolha uma operação: add, sub, mult, div ou fechar");
            operacao = t.nextLine(); // Usar nextLine() consistentemente

            if (operacao.equals("add")) { // Comparação correta
                System.out.println(v1 + "+  " + v2 + " = " + (v1 + v2)); // Soma correta
            }
            else if (operacao.equals("sub")) {
                System.out.println(v1 + " - " + v2 + " = " + (v1 - v2));
            }
            else if (operacao.equals("mult")) {
                System.out.println(v1 + " x " + v2 + " = " + (v1 * v2));
            }
            else if (operacao.equals("div")) {
                if (v2 != 0) {
                    System.out.println(v1 + " / " + v2 + " = " + (v1 / v2));
                } else {
                    System.out.println("Erro: Divisão por zero!");
                }
            }
            else if (!operacao.equals("fechar")) {
                System.out.println("Operação inválida! Tente novamente.");
            }
        }
        
        System.out.println("Calculadora encerrada.");
        t.close();
    }
}