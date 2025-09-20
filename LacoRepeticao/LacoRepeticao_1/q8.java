package LacoRepeticao_1;
/*2
Q8
BASE E EXPOENTE – Crie um programa que apresente como resultado o valor de uma potência de uma
base qualquer elevada a um expoente qualquer, ou seja, BE, em que B é o valor da BASE e E o valor do
EXPOENTE. Os valores da base e do expoente devem ser fornecidos pelo usuário. Dica: Inicie com
valore de base e expoente baixos, como por exemplo base 3 e expoente 4, 34 = 81. */
import java.util.Scanner;
public class q8{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double base, expoente;
        System.out.println("Digite a base: ");
        base = teclado.nextDouble();
        System.out.println("Digite o expoente: ");
        expoente = teclado.nextDouble();
        
        
        System.out.println(base + " elevado a " + expoente + " é " + Math.pow(base, expoente));
        
        teclado.close();
    }
}
