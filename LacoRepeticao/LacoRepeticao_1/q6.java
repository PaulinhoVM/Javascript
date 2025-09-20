package LacoRepeticao_1;

/*Q6
APRESENTAR DIVISEIS POR 4 – Crie uma aplicação que exiba todos os números divisíveis por 4 que
estão entre a faixa de valores de 1 a 200. */
public class q6 {
    public static void main(String[] args) {
        for (int i = 1; i <= 200; i++) {
            if (i % 4 == 0) {
                System.out.println(i);
            }
        }
    }
}
