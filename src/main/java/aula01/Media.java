package aula01;

import java.util.Scanner;

/** Aula 01: entrada, processamento e saída (média de duas notas). */
public class Media {

    /** Calcula a média aritmética de duas notas. */
    public static double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Entrada
        System.out.print("Primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Segunda nota: ");
        double nota2 = sc.nextDouble();

        // 2. Processamento
        double media = calcularMedia(nota1, nota2);

        // 3. Saída
        System.out.printf("Média: %.2f%n", media);
        sc.close();
    }
}
