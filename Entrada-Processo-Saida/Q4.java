/*Q4 – AREA CIRCUNFERÊNCIA – Crie uma aplicação de será responsável por calcular a área de uma
circunferência (pesquise caso tenha dúvidas de como calcular a área de uma circunferência).
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q4 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double raio, area;

    //Armazenamento
    System.out.println("Digite o raio de circunferencia :");
    raio = t.nextDouble();

    //processamento
    area = Math.PI * Math.pow(raio, 2);

    //Saida
    System.out.printf("Área: %.2f%n", area);

}
 
}
}
