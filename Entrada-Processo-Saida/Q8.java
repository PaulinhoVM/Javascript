/*Q8 – PARCELA EM ATRASO – Crie uma aplicação que é responsável por apresentar o valor total de uma
prestação que foi paga em atraso, a formula para realizar o cálculo da prestação é: PRESTAÇÃO =
VALOR = (VALOR * (TAXA / 100) * TEMPO).
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q8 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double valor, prestacao, juros, taxa = 2;
    int tempo;

    //Armazenamento
    System.out.println("Digite o valor da pretação:");
    valor = t.nextDouble();
    
    System.out.println("Digite o tempo de atraso em dias:");
    tempo = t.nextInt();

  //processamento
    juros = valor * (taxa/100) *tempo;
    prestacao = (valor + juros);


   
    System.out.printf("O valor da pretação sera: %.2f%n",prestacao );
     System.out.printf("O valor de juros sera: %.2f%n",juros );
}
 
}
}
