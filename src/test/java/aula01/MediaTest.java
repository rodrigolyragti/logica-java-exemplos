package aula01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MediaTest {
    @Test
    void calculaMediaDeDuasNotas() {
        assertEquals(7.5, Media.calcularMedia(7.0, 8.0), 0.0001);
        assertEquals(0.0, Media.calcularMedia(0.0, 0.0), 0.0001);
    }
}
