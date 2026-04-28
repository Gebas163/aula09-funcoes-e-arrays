// Nome: Gabriel Castro Lara Oliveira
// Matricula: 1261941637

public class App {

    public static int encontrarMaior(int[] vetor) {

        int maior = vetor[0]; 

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }

        return maior;
    }

    public static void main(String[] args) {

        int[] numeros = {67, 71, 2, 25, 85};

        int maiorValor = encontrarMaior(numeros);

        System.out.println("Maior valor: " + maiorValor);
    }
}