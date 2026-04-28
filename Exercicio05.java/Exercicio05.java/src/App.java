//Nome: Gabriel Castro Lara Oliveira
//Matricula: 1261941637

public class App {

    public static double calcularMedia(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }

        return (double) soma / vetor.length;
    }

    public static void main(String[] args) {

        int[] numeros = {51, 1, 15, 27};

        double media = calcularMedia(numeros);

        System.out.printf("Média: %.2f\n", media);
    }
}