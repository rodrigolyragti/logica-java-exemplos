package aula05;

import java.util.Arrays;
import java.util.Scanner;

/** Aula 05: ler e mostrar um array de notas. */
public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        System.out.println(Arrays.toString(notas));
        sc.close();
    }
}
