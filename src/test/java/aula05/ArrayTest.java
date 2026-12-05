package aula05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ArrayTest {
    @Test
    void calculaMediaDoArray() {
        assertEquals(8.2, MediaArray.media(new double[] {7.5, 8.0, 6.5, 9.0, 10.0}), 0.0001);
    }

    @Test
    void encontraPosicaoDoMaior() {
        assertEquals(1, MaiorValor.posicaoDoMaior(new int[] {300, 950, 120, 780}));
        assertEquals(0, MaiorValor.posicaoDoMaior(new int[] {5}));
    }
}
