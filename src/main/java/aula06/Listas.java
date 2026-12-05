package aula06;

import java.util.ArrayList;

/** Aula 06: operações básicas com ArrayList. */
public class Listas {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carlos");

        System.out.println(nomes);          // [Ana, Bruno, Carlos]
        System.out.println(nomes.get(1));   // Bruno
        nomes.set(2, "Duda");               // troca Carlos por Duda
        nomes.remove(0);                    // remove Ana
        System.out.println(nomes.size());   // 2
        System.out.println(nomes.contains("Duda")); // true
    }
}
