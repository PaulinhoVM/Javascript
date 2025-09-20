package LacoRepeticao_1;
/*Q4
SOMAR PARES – Crie uma aplicação que percorra os valores na faixa de 1 a 500 e que no final apresente
a soma de todos os valores pares existentes dentro da faixa percorrida */
public class q4 {
    public static void main(String[] args) {
        int somaTudo = 0;
        for (int i = 0; i < 501; i++){
            if (i % 2 == 0){
                somaTudo +=i;
            }
        }
        System.out.println(somaTudo);
    }
}
