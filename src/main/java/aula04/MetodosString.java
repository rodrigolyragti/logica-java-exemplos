package aula04;

/** Aula 04: os métodos mais usados da classe String. */
public class MetodosString {
    public static void main(String[] args) {
        String curso = "Lógica com Java";
        System.out.println(curso.length());          // 15
        System.out.println(curso.charAt(0));         // L
        System.out.println(curso.toUpperCase());     // LÓGICA COM JAVA
        System.out.println(curso.indexOf("Java"));   // 11
        System.out.println(curso.substring(0, 6));   // Lógica
        System.out.println(curso.contains("com"));   // true
    }
}
