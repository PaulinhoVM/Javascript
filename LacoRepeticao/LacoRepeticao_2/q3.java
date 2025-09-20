package LacoRepeticao_2;
/*Q3
GRAOS DE TRIGO NO TABULEIRO – Elabore um programa que efetue o cálculo e no final apresente o
somatório do número de grãos de tricô que se pode obter num tabuleiro de xadrez (8x8), o programa
deverá obedecer a seguinte regra: colocar um grão de trigo no primeiro quadrado e nos quadrados
seguintes o dobro do quadrado anterior. Ou seja, no primeiro quadro coloca-se 1 grão, no segundo
quadro colocam-se 2 grãos (neste momento têm-se 3 grãos), no terceiro quadro colocam-se 4 grãos
(agora tem-se 7), no quarto quadro colocam-se 8 grãos (agora tem-se 15) até atingir o sexagésimo
quarto quadro (exercício baseado no capítulo 16 do livro “O homem que calculava” de Malba Tahan). */

public class q3 {
    public static void main(String[] args) {
        int tabuleiro = 64, quadrado;
        long graoAtual = 1, somaGrao = 0; 

        for (quadrado = 1; quadrado <= tabuleiro; quadrado++) {
            somaGrao += graoAtual; 
            System.out.println("Quadrado atual: " + quadrado + 
                               " | Grãos: " + graoAtual + 
                               " | Somatório: " + somaGrao);
            graoAtual *= 2; 
        }
    }
}
