package aula07;

import java.util.Scanner;

/** Aula 07: métodos que devolvem um valor com return. */
public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = sc.nextDouble();

        double m = media(n1, n2);
        System.out.println("Média: " + m + " - " + situacao(m));
        sc.close();
    }

    static double media(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    static String situacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        }
        return "Reprovado";
    }
}
