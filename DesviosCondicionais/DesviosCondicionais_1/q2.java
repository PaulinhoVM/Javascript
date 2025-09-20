package DesviosCondicionais.DesviosCondicionais_1;

// Q2 Ler um valor numérico inteiro positivo ou negativo e 
// apresentar o valor lido como sendo um valor
// positivo, ou seja, se o valor lido for menor ou igual a zero, 
//ele deve ser multiplicado por -1


import java.util.Scanner;

public class q2 {
    
     public static void main(String[] args){

        Scanner t = new Scanner(System.in);
        int n1;

        System.out.println("DIGITE O VALOR!");
        n1 = t.nextInt();
        

        if (n1 <=0 ){

            System.out.println(n1* -1);
        }

        t.close();
   }
}
