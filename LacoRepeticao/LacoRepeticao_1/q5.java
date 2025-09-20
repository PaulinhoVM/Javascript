package LacoRepeticao_1;
/*Q5
EXIBIR ÍMPARES – Crie uma aplicação que percorra os valores em uma faixa de 1 a 20 e apresente
todos os valores ímpares existentes dentro desta faixa de valores. */
public class q5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
