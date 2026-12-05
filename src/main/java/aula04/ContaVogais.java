package aula04;

import java.util.Scanner;

/** Aula 04: percorrer uma String com charAt. */
public class ContaVogais {

    /** Conta as vogais (a, e, i, o, u) de um texto, sem diferenciar maiúsculas. */
    public static int contarVogais(String texto) {
        String frase = texto.toLowerCase();
        int vogais = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if ("aeiou".indexOf(c) >= 0) {
                vogais++;
            }
        }
        return vogais;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        System.out.println("Vogais: " + contarVogais(frase));
        sc.close();
    }
}
