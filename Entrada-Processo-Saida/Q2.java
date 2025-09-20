/*Q2 – CALCULAR A QUANTIDADE DE DIAS VIVIDOS – Crie uma aplicação console que solicite do usuário
o ano de nascimento e o ano atual, baseado nestas duas informações exibida a quantidade de dias
vividos até o momento, considere que cada ano contém 365 dias.
 */

//exportação de ferramenta
import java.util.Scanner;

//Nome do progama 
public class Q2 {
    
    //inicio do programa
    public static void main (String[] args){

    //variaveis
    try(Scanner t = new Scanner(System.in)){
    int anoA, anoN, diasV;

    //Armazenamento
    System.out.println("Digite o ano que voce nasceu :");
    anoN = t.nextInt();
    
    System.out.println("Digite o ano atual :");
    anoA= t.nextInt();

   
    //processamento

    diasV = (anoA - anoN)*365;

    System.out.println("Voçe viveu: " +diasV);
}
 
}
}
