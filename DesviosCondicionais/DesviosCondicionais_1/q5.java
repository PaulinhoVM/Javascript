package DesviosCondicionais.DesviosCondicionais_1;
// Q5
// Ler três valores numérico (representados por a, b, c) e efetuar o cálculo da equação completa de
// segundo grau utilizando a formula de baskara (considere todas as possíveis condições para delta: delta
// < 0, delta > 0 e delta = 0). Lembre-se de que é completa a equação de segundo grau que possui
// simultaneamente as variáveis A, B e C diferentes de zero. Caso necessário, pesquise como utilizar
// operação de raiz quadrada.

import java.util.Scanner;

public class q5 {
public static void main (String[] args){
    Scanner t = new Scanner(System.in);

    System.out.println("Equação do segundo grau: ax² + bx + c = 0");
    System.out.println("Digite os valores de a, b e c:");

    double a = t.nextDouble();
    double b = t.nextDouble();
    double c = t.nextDouble();

    if (a == 0) {
        System.out.println("A equação não é do segundo grau (a deve ser diferente de zero).");
    } else {
        double D = b * b - 4 * a * c;
        System.out.println("Delta = " + D);
        if (D < 0) {
            System.out.println("Não existem raízes reais.");
        } else if (D == 0) {
            double x = -b / (2 * a);
            System.out.println("Existe uma raiz real: x = " + x);
        } else {
            double x1 = (-b + Math.sqrt(D)) / (2 * a);
            double x2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Existem duas raízes reais:");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        }
    }
    t.close();
}
}