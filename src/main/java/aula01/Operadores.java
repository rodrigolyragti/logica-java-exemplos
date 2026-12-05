package aula01;

/** Aula 01: divisão inteira, resto e casting. */
public class Operadores {
    public static void main(String[] args) {
        int a = 11, b = 2;
        System.out.println(a / b);          // 5  (divisão entre inteiros)
        System.out.println(a % b);          // 1  (resto da divisão)
        System.out.println((double) a / b); // 5.5 (casting para double)

        double preco = 19.90;
        int inteiro = (int) preco;          // 19 (perde a parte decimal)
        System.out.println(inteiro);
    }
}
