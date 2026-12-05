package aula02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DecisaoTest {
    @Test
    void aprovaComMediaSeteOuMais() {
        assertEquals("Aprovado", Aprovacao.situacao(7.0));
        assertEquals("Reprovado", Aprovacao.situacao(6.9));
    }

    @Test
    void converteNotaEmConceito() {
        assertEquals("A", Conceito.conceito(9.0));
        assertEquals("B", Conceito.conceito(8.5));
        assertEquals("C", Conceito.conceito(7.0));
        assertEquals("D", Conceito.conceito(6.99));
    }

    @Test
    void escreveMesPorExtenso() {
        assertEquals("Janeiro", MesPorExtenso.nomeDoMes(1));
        assertEquals("Março", MesPorExtenso.nomeDoMes(3));
        assertEquals("Dezembro", MesPorExtenso.nomeDoMes(12));
        assertEquals("Mês inválido", MesPorExtenso.nomeDoMes(13));
    }
}
