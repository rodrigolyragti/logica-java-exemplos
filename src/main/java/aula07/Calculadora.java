package aula07;

import java.util.Scanner;

/** Aula 07: calculadora organizada em métodos. */
public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("1 Somar | 2 Subtrair | 3 Multiplicar | 4 Dividir | 0 Sair");
            opcao = sc.nextInt();
            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Dois números: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                double r;
                switch (opcao) {
                    case 1: r = somar(a, b); break;
                    case 2: r = subtrair(a, b); break;
                    case 3: r = multiplicar(a, b); break;
                    default: r = dividir(a, b);
                }
                if (Double.isNaN(r)) {
                    System.out.println("Divisão por zero não permitida");
                } else {
                    System.out.println("Resultado: " + r);
                }
            }
        } while (opcao != 0);
        sc.close();
    }

    static double somar(double a, double b) { return a + b; }
    static double subtrair(double a, double b) { return a - b; }
    static double multiplicar(double a, double b) { return a * b; }

    static double dividir(double a, double b) {
        if (b == 0) {
            return Double.NaN; // "não é um número": sinaliza o erro
        }
        return a / b;
    }
}
