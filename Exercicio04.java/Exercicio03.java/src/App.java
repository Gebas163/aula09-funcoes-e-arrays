// Nome: Gabriel Castro Lara Oliveira
// Matricula: 1261941637

public class App {

    public static int contarPares(int[]vetor) {
        int contador = 0; 

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) {
                contador++;
            }
        }
      return contador;

    }
public static void main(String[] args) {
    int [] numeros = {25, 7, 96, 4, 10, 61};

    int quantidadePares = contarPares(numeros);

    System.out.println("Quantidade  pares: " + quantidadePares);
}

}