package aula03;

import java.util.Scanner;

/** Aula 03: do-while para validar a entrada. */
public class ValidacaoNota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota;
        do {
            System.out.print("Nota (0 a 10): ");
            nota = sc.nextDouble();
            if (nota < 0 || nota > 10) {
                System.out.println("Valor inválido, tente de novo.");
            }
        } while (nota < 0 || nota > 10);

        System.out.println("Nota registrada: " + nota);
        sc.close();
    }
}
