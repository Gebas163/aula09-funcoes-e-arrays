// Nome: Gabriel Castro Lara Oliveira
// Matricula: 1261941637

public class App {

    public static int somarArray(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma = soma + vetor[i];
        }
    
        return soma;
    
    }

    public static void main(String[] args) {
        int[] numeros = {20, 15, 10, 3, 9};
        int resultado = somarArray(numeros);
        System.out.println("Soma: " + resultado);
    }
}