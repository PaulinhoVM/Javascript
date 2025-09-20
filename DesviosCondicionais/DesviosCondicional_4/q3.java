package DesviosCondicionais.DesviosCondicional_4;

/*Q3
CÁLCULO DE NOTA DOS ALUNOS – Crie um programa que deverá solicitar RA, NOTA1, NOTA2 e
NOTAPLURI para 3 alunos diferentes. Em posse das informações, o sistema deverá realizar as seguintes
ações:
a) Calcular a média para cada um dos alunos, aplicando os seguintes pesos 30% para nota1, 40%
para nota2 e 30% para notapluri.
b) Deverá apresentar o RA e MÉDIA de cada um dos alunos.
c) Deverá apresentar a média geral das notas dos alunos (some as médias calculas e divida por
três).
d) Deverá apresentar o RA e a mensagem APROVADO (média >= 7.0) ou REPROVADO (média < 7).
e) Deverá exibir uma mensagem informando quantos alunos foram aprovados e quantos foram
reprovados.
f) Deverá exibir o RA e MÉDIA ordenados do menor para o maior, para realizar a ordenação
considere as médias calculadas. */

import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota1, nota2, notaPluri, media1 = 0, media2 = 0, media3 = 0, maior, menor;
        int ra1 = 0, ra2 = 0, ra3 = 0, reprovados = 0, aprovados = 0;

        for (int i = 1; i < 4; i++) {
            System.out.println("Digite a sua nota 1: ");
            nota1 = teclado.nextDouble();
            System.out.println("Digite sua nota2: ");
            nota2 = teclado.nextDouble();
            System.out.println("Digite sua nota pluri: ");
            notaPluri = teclado.nextDouble();
            if (i == 1) {
                System.out.println("Digite seu RA: ");
                ra1 = teclado.nextInt();
                media1 = (nota1 * 0.3) + (nota2 * 0.4) + (notaPluri * 0.3);

            } else if (i == 2) {
                System.out.println("Digite seu RA: ");
                ra2 = teclado.nextInt();
                media2 = (nota1 * 0.3) + (nota2 * 0.4) + (notaPluri * 0.3);
            } else {
                System.out.println("Digite seu RA: ");
                ra3 = teclado.nextInt();
                media3 = (nota1 * 0.3) + (nota2 * 0.4) + (notaPluri * 0.3);
            }
        }
        maior = Math.max(media1, Math.max(media2, media3));
        menor = Math.min(media1, Math.min(media2, media3));

        if (media1 >= 7.0) {
            System.out.println("O aluno com RA " + ra1 + " está APROVADO.");
            aprovados += 1;
        } else {
            System.out.println("O aluno com RA " + ra1 + " está REPROVADO.");
            reprovados += 1;
        }
        if (media2 >= 7.0) {
            System.out.println("O aluno com RA " + ra2 + " está APROVADO.");
            aprovados += 1;
        } else {
            System.out.println("O aluno com RA " + ra2 + " está REPROVADO.");
            reprovados += 1;
        }
        if (media3 >= 7.0) {
            System.out.println("O aluno com RA " + ra3 + " está APROVADO.");
            aprovados += 1;
        } else {
            System.out.println("O aluno com RA " + ra3 + " está REPROVADO.");
            reprovados += 1;
        }

        System.out.println(" A média do aluno" + ra1 + "é: " + media1);
        System.out.println(" A média do aluno" + ra2 + "é: " + media2);
        System.out.println(" A média do aluno" + ra3 + "é: " + media3);
        System.out.println("A quantidade de aprovaos é: " + aprovados + " A quantidade de reprovados é: " + reprovados);
        System.out.println("A maior média é: " + maior);
        System.out.println("A menor média é: " + menor);
        System.out.println(" A média geral é: " + (media1 + media2 + media3) / 3);

        if (media1 == menor)
            System.out.println("Aluno " + ra1 + ": " + media1);
        else if (media2 == menor)
            System.out.println("Aluno " + ra2 + ": " + media2);
        else
            System.out.println("Aluno " + ra3 + ": " + media3);

        if ((media1 != maior) && (media1 != menor))
            System.out.println("Aluno " + ra1 + ": " + media1);
        else if ((media2 != maior) && (media2 != menor))
            System.out.println("Aluno " + ra2 + ": " + media2);
        else
            System.out.println("Aluno " + ra3 + ": " + media3);

        if (media1 == maior)
            System.out.println("Aluno " + ra1 + ": " + media1);
        else if (media2 == maior)
            System.out.println("Aluno " + ra2 + ": " + media2);
        else
            System.out.println("Aluno " + ra3 + ": " + media3);

        teclado.close();
    }

}
