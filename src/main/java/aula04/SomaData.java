package aula04;

/** Aula 04: substring + Integer.parseInt para separar uma data. */
public class SomaData {

    /** Soma dia, mês e ano de uma data no formato dd/mm/aaaa. */
    public static int somarPartes(String data) {
        int dia = Integer.parseInt(data.substring(0, 2));
        int mes = Integer.parseInt(data.substring(3, 5));
        int ano = Integer.parseInt(data.substring(6));
        return dia + mes + ano;
    }

    public static void main(String[] args) {
        String data = "22/05/2020";
        System.out.println("Soma: " + somarPartes(data)); // 2047
    }
}
