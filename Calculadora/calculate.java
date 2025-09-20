package Calculadora;
public class calculate {
    

    public static void main(String[] args) {
        sum(10, 20);
       sub(10, 20);
       mult(10, 20);
       div(10, 20);


    }

    // funções 
    static void sum(int x, int y) {
    
            System.out.println(x + y);
  }
   static void sub(int x, int y) {
    
            System.out.println(x - y);
  }
   static void mult(int x, int y) {
    
            System.out.println(x * y);
  }
   static void div(int x, int y) {
    
            System.out.println(x / y);
  }


    
}

