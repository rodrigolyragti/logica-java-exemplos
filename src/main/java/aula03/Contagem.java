package aula03;

/** Aula 03: contar de 1 a 5 com while e com for. */
public class Contagem {
    public static void main(String[] args) {
        // com while
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        // com for
        for (int j = 1; j <= 5; j++) {
            System.out.println(j);
        }
    }
}
