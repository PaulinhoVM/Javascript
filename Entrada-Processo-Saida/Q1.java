/*Q1 – CALCULAR A MÉDIA NOTAS – Crie uma aplicação console que dado o valor de 3 notas escolares
de 0 a 10 deverá calcular a média.
 
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q1 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double n1, n2, n3, m;

    //Armazenamento
    System.out.println("Digite sua primeira nota :");
    n1 = t.nextDouble();
    
    System.out.println("Digite sua segunda nota :");
    n2 = t.nextDouble();

    System.out.println("Digite sua terceira nota :");
    n3 = t.nextDouble();

    //processamento

    m = (n1+n2+n3)/3;

    System.out.println("Sua média é :" + m);
}
 
}
}
