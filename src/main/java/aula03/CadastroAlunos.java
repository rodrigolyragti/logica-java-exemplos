package aula03;

import java.util.Scanner;

/** Aula 03: laço com break (repete até o usuário digitar "fim"). */
public class CadastroAlunos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantidade = 0;
        while (true) {
            System.out.print("Nome do aluno (ou fim): ");
            String nome = sc.nextLine();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            quantidade++;
        }
        System.out.println("Alunos cadastrados: " + quantidade);
        sc.close();
    }
}
