package DesviosCondicionais.DesviosCondicionais_1;

//Q3
// Ler os valores de quatro notas escolares de um aluno. 
// Calcular a média aritmética e apresentar a
// seguinte mensagem “aprovado” se a média obtida for maior ou igual a 5, 
// caso contrário, apresentar a
// mensagem “reprovado”. Informar junto de cada mensagem o valor da média obtida.


import java.util.Scanner;

public class q3 {
    

     public static void main(String[] args){

        Scanner t = new Scanner(System.in);
        double n1,n2,n3,n4, media;

        System.out.println("DIGITE SUAS NOTAS!");
        n1 = t.nextDouble();
        n2 = t.nextDouble();
        n3 = t.nextDouble();
        n4 = t.nextDouble();

        media = (n1+n2+n3+n4) /4; 

        if (media >= 5 ){

            System.out.println("APROVADO :)");
        }else{
            System.out.println("REPROVADO :(");
        }

        t.close();
   }
}
