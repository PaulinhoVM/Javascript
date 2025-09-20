/*Q5 – INFORMAÇÕES SALARIAIS – Crie uma aplicação que forneça várias informações salariais referente
ao salário de um determinado professor que ganha R$ 25,00 por hora/aula. A aplicação criada deverá:
a) Solicitar qual a quantidade de aulas semanais que o professor leciona;
b) Deverá apresentar o salário bruto mensal, considerando que o mês é composto por 4 semanas e
que o professor tem um acréscimo de 10% (referente ao vale alimentação, vale transporte e plano de
saúde).
c) Deverá apresentar os valores descontados em folha de pagamento, que são 5% de IR e 7% de INSS.
d) Deverá apresentar o valor do salário líquido do professor (salário bruto menos os descontos).
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q5 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    Double  Sbruto, Descontos, Sliquido ;
    int Aula;
    Double ValorH = 25.00;
    //Armazenamento
    System.out.println("Quantidade de aula por semana:");
    Aula= t.nextInt();
    
    //processamento
    Sbruto = (Aula * ValorH) *10;
    Descontos = Sbruto /12 *100;
    Sliquido = Descontos - Sbruto; 
    

System.out.printf("Seu salário bruto é: %.2f%n", Sbruto);
System.out.printf("Seu salário líquido é: %.2f%n", Sliquido);
System.out.printf("Seus descontos são: %.2f%n", Descontos);

}
 
}
}
