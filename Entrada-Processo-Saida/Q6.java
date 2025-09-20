/*ONVERSÕES DE TEMPERATURA – Crie uma aplicação que dado um valor de temperatura em
graus Celsius deverá apresentar o resultado convertido em graus Fahrenheit.
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q6 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double G, Gf;

    //Armazenamento
    System.out.println("Digite a quantidade de graus celcius :");
    G = t.nextDouble();
   
    //processamento

    Gf= (G * 9/5) + 32;

    System.out.println("Graus celcius: "+G);
    System.out.printf("Graus Fahrenheit: %.2f°F%n",Gf);
}
 
}
}
