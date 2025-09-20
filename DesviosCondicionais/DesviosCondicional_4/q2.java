package DesviosCondicionais.DesviosCondicional_4;

/*Q2
CÁLCULO DINHEIRO PARA VIAGEM – Crie um programa para calcular várias informações financeiras
de um grupo de 4 amigos brasileiros que deseja viajar para um intercambio, o programa deverá
solicitar: a) Cotação diária das seguintes moedas, Dólar, Euro e Libra Esterlina;
b) O primeiro Nome (estude como armazenar nomes na linguagem C) e quantidade de Reais que cada
um dos 4 amigos deseja levar.
Após informar todos os dados, o programa deverá exibir os seguintes resultados:
a) Deverá exibir a soma total juntando todos os valores em reais dos amigos.
b) Deverá exibir o nome e valor do amigo que contiver a maior quantidade de reais.
c) Deverá exibir o nome e valor do amigo que contiver a menor quantidade de reais.
d) Deverá exibir o nome de cada um dos amigos e a quantidade de dinheiro que cada um terá para
gastar na viagem já convertida em cada das moedas (aplique o valor das cotações), a mensagem
deverá ser algo como “Joao tem X reais, convertidos terá Y dólares, Z euros e W libras.”
e) Deverá exibir também os valores ordenados em reais do menor para o maior. */
import java.util.ArrayList;
import java.util.Scanner;
public class q2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double dolar = 0, euro = 0, libraEsterlina = 0, reais = 0, maisRico = 0, maisPobre = 0;
        ArrayList<String> pessoas = new ArrayList<>();
        ArrayList<Double> qntdReais = new ArrayList<>();
        
        String nome = "", nomeRico = "", nomePobre = "";
        
       
        System.out.println("Digite a cotaçao do dolar atualmente: ");
        dolar = teclado.nextDouble();
        System.out.println("Digite a cotaçao do euro atualmente: ");
        euro = teclado.nextDouble();
        System.out.println("Digite a cotaçao da libra esterlina atualmente: ");
        libraEsterlina = teclado.nextDouble();

        for (int i = 1; i <= 4; i++){
            System.out.println("Digite seu nome: ");
            nome = teclado.nextLine();
            System.out.println("Beleza " + nome + " agora digite quanto vai levar: ");
            reais = teclado.nextDouble();
            
            teclado.nextLine();
            
            if (i == 1){
                maisPobre = reais;
            }
            
            System.out.println("voce tera: " + reais/ dolar + "Em dolares");
            System.out.println("voce tera: " + reais / libraEsterlina + "Libra Esterlina");
            System.out.println("voce tera: " + reais/ euro + "Em euro");
            
            pessoas.add(nome);
            qntdReais.add(reais);      
            
            if (reais > maisRico){
                nomeRico = nome;
                maisRico = reais;   
            };
            if (reais < maisPobre){
                nomePobre = nome;
                maisPobre = reais;
            };
            
        }
        System.out.println("a pessoa com mais dinheiro é " + nomeRico + " com " + maisRico);
        System.out.println("a pessoa com menos dinheiro é " + nomePobre + " com " + maisPobre); 
        teclado.close();    
    }
    
}
