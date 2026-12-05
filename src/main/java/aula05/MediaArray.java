package aula05;

/** Aula 05: for-each para somar os elementos de um array. */
public class MediaArray {

    /** Calcula a média dos valores do array. */
    public static double media(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    public static void main(String[] args) {
        double[] notas = {7.5, 8.0, 6.5, 9.0, 10.0};
        System.out.printf("Média: %.2f%n", media(notas));
    }
}
