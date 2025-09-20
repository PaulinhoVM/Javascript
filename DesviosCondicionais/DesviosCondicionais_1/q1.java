
// Q1
// Leia dois valores numéricos inteiros e apresente o resultado da diferença 
// do maior valor pelo menor
// valor.

package DesviosCondicionais.DesviosCondicionais_1;

import java.util.Scanner;

public class q1 {

    public static void main(String[] args){

        Scanner t = new Scanner(System.in);
        int n1,n2;

        System.out.println("DIGITE 2 VALORES!");
        n1 = t.nextInt();
        n2 = t.nextInt();

        if (n1>n2){

            System.out.println(n1 + " É O MAIOR ");

        } 
        else if (n2>n1) {

             System.out.println(n2 + " É O MAIOR ");

        }else{
            System.out.println("OS DOIS VALORES SÃO IGUAIS");
        }

        t.close();
    }
    
    
}
