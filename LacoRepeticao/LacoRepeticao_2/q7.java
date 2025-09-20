package LacoRepeticao_2;
/*Q7
SOMAR FATORIAIS ÍMPARES DE 1 A 20 – Crie um programa que realize a soma de todos os fatoriais
dos valores ímpares entre 1 e 20, no final o programa deverá apresentar a soma e número de valores
ímpares. */
public class q7 {
    public static void main(String[] args) {
        int somaTudo = 0;
        int contadorImpares = 0;

        for (int numero = 1; numero <= 20; numero++) {
            if (numero % 2 != 0) {
                int fatorial = 1;
                for (int i = 1; i <= numero; i++) {
                    fatorial *= i;
                }
                somaTudo += fatorial;
                contadorImpares++;
                System.out.println("Fatorial de " + numero + " = " + fatorial);
            }
        }

        System.out.println("Soma de todos os fatoriais ímpares: " + somaTudo);
        System.out.println("Quantidade de números ímpares: " + contadorImpares);
    }
}
