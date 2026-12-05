package aula05;

/** Aula 05: encontrar o maior valor e a posição dele. */
public class MaiorValor {

    /** Devolve a posição (índice) do maior valor do array. */
    public static int posicaoDoMaior(int[] valores) {
        int maior = valores[0];
        int posicao = 0;
        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > maior) {
                maior = valores[i];
                posicao = i;
            }
        }
        return posicao;
    }

    public static void main(String[] args) {
        int[] vendas = {300, 950, 120, 780};
        int posicao = posicaoDoMaior(vendas);
        System.out.println("Maior: " + vendas[posicao] + " na posição " + posicao);
    }
}
