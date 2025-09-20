package DesviosCondicionais.DesviosCondicional_4;

/*Q1
FIGURAS GEOMÉTRICAS – Crie um programa que seja capaz de calcular a área de 4 figuras geométricas,
são elas, retângulo, triângulo, quadrado e círculo, todas as informações de dimensões das figuras
devem ser fornecidas pelo usuário do sistema. Após o fornecimento dos dados, o sistema deverá
realizar o cálculo das áreas de cada figura e exibir os seguintes resultados:
a) A área calculada para cada figura geométrica.
b) A figura geométrica com menor área.
c) A figura geométrica com maior área.
d) Exibir as áreas das figuras geométricas de forma crescente (da menor para a maior). */

import java.util.Scanner;
public class q1{
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    double retanguloLargura, retanguloAltura, trianguloBase, trianguloAltura, quadradoLado, circuloRaio, areaRetangulo,areaQuadrado,areaTriangulo, areaCirculo, menor, maior;
    
    
    System.out.print("Digite a largura do retângulo: ");
    retanguloLargura = teclado.nextDouble();
    
    System.out.print("Digite a altura do retângulo: ");
    retanguloAltura = teclado.nextDouble();
    
    System.out.print("Digite a base do triângulo: ");
    trianguloBase = teclado.nextDouble();
    
    System.out.print("Digite a altura do triângulo: ");
    trianguloAltura = teclado.nextDouble();
    
    System.out.print("Digite o lado do quadrado: ");
    quadradoLado = teclado.nextDouble();
    
    System.out.print("Digite o raio do círculo: ");
    circuloRaio = teclado.nextDouble();
    areaRetangulo = retanguloLargura * retanguloAltura;
    areaTriangulo = (trianguloBase * trianguloAltura) / 2;
    areaQuadrado = quadradoLado * quadradoLado;
    areaCirculo = Math.PI * circuloRaio * circuloRaio; 
    
    System.out.println("\nÁreas das figuras geométricas:");
    System.out.println("Retângulo: " + areaRetangulo);
    System.out.println("Triângulo: " + areaTriangulo);
    System.out.println("Quadrado: " + areaQuadrado);
    System.out.println("Círculo: " + areaCirculo);
    
    menor = areaRetangulo;
    maior = areaRetangulo;
     
    String menorFigura = "Retângulo";
    String maiorFigura = "Retângulo";

        if (areaTriangulo < menor) { menor = areaTriangulo; menorFigura = "Triângulo"; }
        if (areaQuadrado < menor) { menor = areaQuadrado; menorFigura = "Quadrado"; }
        if (areaCirculo < menor) { menor = areaCirculo; menorFigura = "Círculo"; }
        if (areaTriangulo > maior) { maior = areaTriangulo; maiorFigura = "Triângulo"; }
        if (areaQuadrado > maior) { maior = areaQuadrado; maiorFigura = "Quadrado"; }
        if (areaCirculo > maior) { maior = areaCirculo; maiorFigura = "Círculo"; }
    System.out.println("\nFigura com menor área: " + menorFigura);
    System.out.println("Figura com maior área: " + maiorFigura);

    teclado.close();
}
}