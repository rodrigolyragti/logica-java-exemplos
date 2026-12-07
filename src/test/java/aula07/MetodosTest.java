package aula07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MetodosTest {
    @Test
    void calculaMedia() {
        assertEquals(7.5, Notas.media(7, 8), 0.0001);
    }

    @Test
    void classificaSituacao() {
        assertEquals("Aprovado", Notas.situacao(7.0));
        assertEquals("Recuperação", Notas.situacao(5.0));
        assertEquals("Reprovado", Notas.situacao(4.9));
    }

    @Test
    void fazAsQuatroOperacoes() {
        assertEquals(10.0, Calculadora.somar(8, 2), 0.0001);
        assertEquals(6.0, Calculadora.subtrair(8, 2), 0.0001);
        assertEquals(16.0, Calculadora.multiplicar(8, 2), 0.0001);
        assertEquals(4.0, Calculadora.dividir(8, 2), 0.0001);
    }

    @Test
    void divisaoPorZeroDevolveNaN() {
        assertTrue(Double.isNaN(Calculadora.dividir(5, 0)));
    }
}
