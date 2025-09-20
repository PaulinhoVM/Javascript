package LacoRepeticao_3;



// Q1
// FIBONACCI – Crie uma que apresente a série Fibonacci até o décimo quinto termo.
// A série Fibonacci é formada pela sequência: 1, 1, 2, 3, 5, 8, 13, 21, 34, 
//... etc. Esta série se caracteriza pela soma de um
// termo posterior com o seu anterior subsequente


import java.util.Scanner;

public class q1{

    public static void main(String[] args) {
        
        Scanner t = new Scanner(System.in);
        int a = 1;
        int b = 1;

        System.out.println(a + "," + b);

        for(int i = 3; i<= 15; i++){

            int c = a + b;
            System.out.println(a + "," + b + "," + c);
            a = b;
            b = c;
        }

        t.close();
    }




}


