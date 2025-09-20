package LacoRepeticao_2;

/* Q1
FIBONACCI – Crie uma que apresente a série Fibonacci até o décimo quinto termo. A série Fibonacci é
formada pela sequência: 1, 1, 2, 3, 5, 8, 13, 21, 34, ... etc. Esta série se caracteriza pela soma de um
termo posterior com o seu anterior subsequente */
public class q1 {
        public static void main(String[] args) {
                int anterior = 1, sucessor = 2, somador = 0;
                for(int i = 1; i <16; i ++){
                        System.out.println(anterior);
                        
                        somador = sucessor + anterior;
                        anterior = sucessor;
                        sucessor = somador;                                         
                }
            
        }
}
