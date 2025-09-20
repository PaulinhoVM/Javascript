package LacoRepeticao_1;

// Q1 QUADRADO – 
// Crie uma aplicação de percorra do número 15 ao número 50 
// e apresente o valor ao quadrado de cada um dos valores entre 15 e 50.





public class q1 {

    public  static void main (String[] args){

    
        // Laço de repetição "FOR", enquanto 15 for menor, igual a 50 ele 
        //continuara o codigo abaixo
        
        for (int i = 15; i <= 50; i++){


           // Variavel "i" tem o valor de 15 
           // "i" sera multiplicado for ele mesmo, no caso ao quadrado 

           if ( i % 2 == 0 ){
           System.out.println((i * i)+ " É PAR");
           }
           

        }
    
        
    }
    
}
