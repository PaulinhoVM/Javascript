/*Q9 – COVERSÃO MONETÁRIA – Crie uma aplicação que deve receber do usuário um determinado valor
em REAIS, e também a cotação do Dolar e Euro, baseado nestas informações, o programa deverá
calcular e apresentar qual o valor que o usuário tem em Doláres e Euros convertidos.
 
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q9 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double real, dolar, euro;

    //Armazenamento
    System.out.println("Digite a quantidade em real (R$) :");
    real = t.nextDouble();
    

    //processamento

    dolar = real /6.70;
    euro = real /5.70;
    System.out.println("Com a entrada de "+real+" voce tera:");
    System.out.printf(" em dolar %.2f%n:",dolar);
    System.out.printf(" em euro %.2f%n:",euro);
}
 
}
}
