/*VOLUME LATA DE OLÉO – Crie uma aplicação deva apresentar o volume de uma lata de óleo
baseado em sua altura e raio, a formula para o cálculo é VOLUME = 3.14149 * R2 * ALTURA.
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q7 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double altura, raio, volume;

    //Armazenamento
    System.out.println("Digite a altura da lata :");
    altura = t.nextDouble();
    
    System.out.println("Digite a altura do raio :");
    raio = t.nextDouble();

    //processamento
    volume = Math.PI * Math.pow(raio, 2)*altura;

    //saida

    System.out.printf("O volume da late é :%.2f%n", volume);
}
 
}
}
