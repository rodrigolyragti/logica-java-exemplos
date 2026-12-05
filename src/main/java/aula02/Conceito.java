package aula02;

import java.util.Scanner;

/** Aula 02: if / else if / else encadeados. */
public class Conceito {

    /** Converte uma nota de 0 a 10 em conceito (A, B, C ou D). */
    public static String conceito(double nota) {
        if (nota >= 9.0) {
            return "A";
        } else if (nota >= 8.0) {
            return "B";
        } else if (nota >= 7.0) {
            return "C";
        } else {
            return "D";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota: ");
        double nota = sc.nextDouble();

        System.out.println("Conceito: " + conceito(nota));
        sc.close();
    }
}
