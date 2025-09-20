package Calculadora;

public class calculate2 {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Uso: java calculate2 <operacao> <num1> <num2>");
            return;
        }

        int x = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Comparação dos números
        if (x > y) {
            System.out.println("O número maior é " + x);
        } else if (y > x) {
            System.out.println("O número maior é " + y);
        } else {
            System.out.println("Os números são iguais");
        }

        // Operações
        if (args[0].equals("add")) {
            sum(x, y);
        } else if (args[0].equals("sub")) {
            sub(x, y);
        } else if (args[0].equals("mult")) {
            mult(x, y);
        } else if (args[0].equals("div")) {
            div(x, y);
        } else {
            System.out.println("NO CODE");
        }
    }

    static void sum(int x, int y) {
        System.out.println("Resultado da soma: " + (x + y));
    }

    static void sub(int x, int y) {
        System.out.println("Resultado da subtração: " + (x - y));
    }

    static void mult(int x, int y) {
        System.out.println("Resultado da multiplicação: " + (x * y));
    }

    static void div(int x, int y) {
        if (y == 0) {
            System.out.println("Erro: divisão por zero!");
        } else {
            System.out.println("Resultado da divisão: " + (x / y));
        }
    }
}
