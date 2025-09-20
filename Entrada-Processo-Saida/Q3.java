/*Q3 – CALCULAR O GASTO TOTAL DA FACULDADE – Crie uma aplicação consome que deverá calcular o
valor mensal/anual total gasto com a faculdade, esse cálculo deverá ser composto por: a) Valor da
mensalidade; b) Custo com transporte (van, ônibus, uber, taxi, carona, etc. cada aluno deverá adicionar
o custo de transporte de acordo com seu uso); c) Custo de alimentação (lanches, refrigerantes, etc.).
No final o sistema deverá exibir o custo total mensal e anual.
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q3 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    double Mensal, Transporte, TotalF, TotalT, Total;

    //Armazenamento
    System.out.println("Digite o valor da mensalidade :");
    Mensal = t.nextDouble();
    
    System.out.println("Digite o valor do seu transporte :");
    Transporte= t.nextDouble();

   
    //processamento

    TotalF = Mensal * 12;
    TotalT = Transporte * 12;
    Total = TotalF + TotalT;

    System.out.printf("Faculdade anual: %.2f%n", TotalF);
    System.out.printf("Transporte anual:  %.2f%n", TotalT);
    System.out.printf("Total de gastos anual:  %.2f%n", Total);
}
 
}
}
