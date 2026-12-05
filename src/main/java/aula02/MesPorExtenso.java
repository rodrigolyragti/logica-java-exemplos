package aula02;

import java.util.Scanner;

/** Aula 02: switch. */
public class MesPorExtenso {

    /** Devolve o nome do mês (1 a 12) ou "Mês inválido". */
    public static String nomeDoMes(int mes) {
        String nome;
        switch (mes) {
            case 1:
                nome = "Janeiro";
                break;
            case 2:
                nome = "Fevereiro";
                break;
            case 3:
                nome = "Março";
                break;
            case 4:
                nome = "Abril";
                break;
            case 5:
                nome = "Maio";
                break;
            case 6:
                nome = "Junho";
                break;
            case 7:
                nome = "Julho";
                break;
            case 8:
                nome = "Agosto";
                break;
            case 9:
                nome = "Setembro";
                break;
            case 10:
                nome = "Outubro";
                break;
            case 11:
                nome = "Novembro";
                break;
            case 12:
                nome = "Dezembro";
                break;
            default:
                nome = "Mês inválido";
        }
        return nome;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número do mês (1 a 12): ");
        int mes = sc.nextInt();

        System.out.println(nomeDoMes(mes));
        sc.close();
    }
}
