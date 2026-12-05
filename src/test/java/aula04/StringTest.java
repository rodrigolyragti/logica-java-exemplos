package aula04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StringTest {
    @Test
    void somaAsPartesDaData() {
        assertEquals(2047, SomaData.somarPartes("22/05/2020"));
    }

    @Test
    void contaVogaisSemDiferenciarMaiusculas() {
        assertEquals(5, ContaVogais.contarVogais("AEIOU"));
        assertEquals(5, ContaVogais.contarVogais("Programa Java"));
        assertEquals(0, ContaVogais.contarVogais("xyz"));
    }
}
