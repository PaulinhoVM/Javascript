package LacoRepeticao_1;

/*Q2
TABUADA – Crie uma aplicação que apresente o resultado de uma tabuada de um número qualquer
fornecido pelo usuário, por exemplo, se o usuário fornecer o número 2, deverá ser impresso os valores
da seguinte forma:
2 x 1 = 2
2 x 2 = 4
2 x 3 = 6
(...)
2 x 10 = 20 */

import java.util.Scanner;
public class q2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero;
        System.out.println("Digite o numero que deseja ver a tabuada");
        numero = teclado.nextInt();
        for (int i = 0; i <11; i ++){ 
            System.out.println(numero + " X " + i + " = " + numero * i);
        }
    teclado.close();   
    }
}
