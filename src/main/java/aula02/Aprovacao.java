package aula02;

import java.util.Scanner;

/** Aula 02: if / else. */
public class Aprovacao {

    /** Devolve "Aprovado" se a média for 7 ou mais; senão, "Reprovado". */
    public static String situacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Média: ");
        double media = sc.nextDouble();

        System.out.println(situacao(media));
        sc.close();
    }
}
