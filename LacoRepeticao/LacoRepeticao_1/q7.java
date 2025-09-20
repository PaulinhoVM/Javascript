package LacoRepeticao_1;
/*Q7
POTÊNCIA – Crie uma aplicação que apresenta o resultado das potências de 3, variando do expoente
0 até o expoente 15. Deve ser considerado que qualquer número elevado a zero é 1, e elevado a 1 é
ele próprio. Deverá ser apresentado, observando a seguinte definição:
30 = 1
31 = 3
32 = 9
(...)
315=14348907 */
public class q7 {
    public static void main(String[] args) {
        for(int i = 0; i < 16; i++){
            System.out.println( 3 +" elevado a " + i + " da "  + Math.pow(3 ,i));
        }
    }
    
}
