package LacoRepeticao_3;

import java.util.Scanner;

//Q2
// CONVERSÃO GRAUS – Crie um programa que apresente os valores de conversão de graus Celsius em
// Fahrenheit, de 10 em 10 graus, iniciando a contagem em 10 graus Celsius 
// e finalizando em 100 graus
// Celsius. O programa deverá apresentar os valores das duas temperaturas

public class q2 {

     //inicio do programa
    public static void main(String[] args) {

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
