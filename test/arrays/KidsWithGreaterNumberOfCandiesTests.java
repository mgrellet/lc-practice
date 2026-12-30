package arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

public class KidsWithGreaterNumberOfCandiesTests {

    // Ejemplos del enunciado

    @Test
    void ejemplo1() {
        assertEquals(List.of(true, true, true, false, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 2, 3, 5, 1, 3 }, 3));
    }

    @Test
    void ejemplo2() {
        assertEquals(List.of(true, false, false, false, false), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 4, 2, 1, 1, 2 }, 1));
    }

    @Test
    void ejemplo3() {
        assertEquals(List.of(true, false, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 12, 1, 12 }, 10));
    }

    // Casos borde según las restricciones

    @Test
    void dosChicos() {
        assertEquals(List.of(true, false), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 5, 1 }, 1));
    }

    @Test
    void empateJustoConElMaximo() {
        assertEquals(List.of(true, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 2, 5 }, 3));
    }

    @Test
    void todosIguales() {
        assertEquals(List.of(true, true, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 4, 4, 4 }, 1));
    }

    @Test
    void maximoAlFinal() {
        assertEquals(List.of(false, false, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(new int[] { 1, 2, 10 }, 2));
    }

    @Test
    void largoMaximo() {
        int[] candies = new int[100];
        Arrays.fill(candies, 100);

        assertEquals(Collections.nCopies(100, true), KidsWithGreaterNumberOfCandies.kidsWithCandies(candies, 50));
    }
}
