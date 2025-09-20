package Aula06;

import java.util.Scanner;

public class Area {

    public static void main(String[] args) {

        Scanner t = new Scanner(System.in);
        double n1, n2, res;


        System.out.println("Digite os valores da area :");
        n1 = t.nextDouble();
        n2 = t.nextDouble();

        res = mult(n1, n2);

        System.out.println("A multiplicação da area é " + res);

        t.close();
    }
        public static double mult (double v1, double v2){

            double res = 0.0;

            res = v1 * v2;
            return res;
        }
    
}
