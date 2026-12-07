package aula07;

/** Aula 07: métodos void, com e sem parâmetros. */
public class Moldura {
    public static void main(String[] args) {
        linha();
        saudar("Ana");
        linha();
    }

    // void sem parâmetros: faz sempre a mesma coisa
    static void linha() {
        for (int i = 0; i < 30; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // void com parâmetro: usa o valor recebido
    static void saudar(String nome) {
        System.out.println("Olá, " + nome + "!");
    }
}
