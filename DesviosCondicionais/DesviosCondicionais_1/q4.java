package DesviosCondicionais.DesviosCondicionais_1;

// Q4
// Ler os valores de quatro notas escolares de um aluno. Calcular a média aritmética 
// e apresentar a mensagem “aprovado” se a média obtida for maior ou igual a 7
// caso contrário, o prova deve solicitar
// a nota de exame do aluno e calcular a nova média aritmética entre a nota 
// de exame e a primeira média aritmética. Se o valor da nova média for maior ou igual a 5
// apresentar a mensagem “aprovado em exame”, caso contrário
// apresentar a mensagem “reprovado”. Informar junto de cada mensagem

import java.util.Scanner;

public class q4 {
    
     public static void main(String[] args){

        Scanner t = new Scanner(System.in);
        double n1,n2,n3,n4, exame, media;

        System.out.println("DIGITE SUAS NOTAS!");
        n1 = t.nextDouble();
        n2 = t.nextDouble();
        n3 = t.nextDouble();
        n4 = t.nextDouble();

        media = (n1+n2+n3+n4) /4; 

        if (media >= 7 ){

            System.out.println(media +"APROVADO :)");

        }else if (media >= 5) {

            System.out.println(media + "DIGITE A NOTA DO EXAME ");
            exame = t.nextDouble();

            media = (media + exame) /2;

        }else if (media >= 5){

            System.out.println(media +"APROVADO :)");
        }else{

            System.out.println(media + "REPROVADO!");
        }

        t.close();
   }
    
}
