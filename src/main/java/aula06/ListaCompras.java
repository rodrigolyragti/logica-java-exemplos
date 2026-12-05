package aula06;

import java.util.ArrayList;
import java.util.Scanner;

/** Aula 06: lista que cresce conforme o usuário digita. */
public class ListaCompras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> compras = new ArrayList<>();
        while (true) {
            System.out.print("Produto (ou FIM): ");
            String produto = sc.nextLine();
            if (produto.equalsIgnoreCase("FIM")) {
                break;
            }
            compras.add(produto);
        }
        for (String item : compras) {
            System.out.println("- " + item);
        }
        System.out.println(compras.size() + " itens");
        sc.close();
    }
}
