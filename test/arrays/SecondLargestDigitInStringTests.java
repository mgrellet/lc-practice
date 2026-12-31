package arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SecondLargestDigitInStringTests {

    // Ejemplos del enunciado

    @Test
    void ejemplo1() {
        assertEquals(2, SecondLargestDigitInString.secondHighest("dfa12321afd"));
    }

    @Test
    void ejemplo2() {
        assertEquals(-1, SecondLargestDigitInString.secondHighest("abc1111"));
    }

    // Casos borde según las restricciones

    @Test
    void sinDigitos() {
        assertEquals(-1, SecondLargestDigitInString.secondHighest("abc"));
    }

    @Test
    void unSoloCaracter() {
        assertEquals(-1, SecondLargestDigitInString.secondHighest("7"));
    }

    @Test
    void mayorRepetido() {
        assertEquals(3, SecondLargestDigitInString.secondHighest("9a9b3"));
    }

    @Test
    void digitosEnOrdenCreciente() {
        assertEquals(8, SecondLargestDigitInString.secondHighest("123456789"));
    }

    @Test
    void digitosEnOrdenDecreciente() {
        assertEquals(8, SecondLargestDigitInString.secondHighest("987654321"));
    }

    @Test
    void elSegundoApareceDespuesDelMayor() {
        assertEquals(5, SecondLargestDigitInString.secondHighest("2a8b5"));
    }

    @Test
    void elSegundoEsCero() {
        assertEquals(0, SecondLargestDigitInString.secondHighest("ck077"));
    }

    @Test
    void largoMaximo() {
        String s = "a".repeat(498) + "45";

        assertEquals(4, SecondLargestDigitInString.secondHighest(s));
    }
}
