package arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class SumArray1dTests {

    // Ejemplos del enunciado

    @Test
    void ejemplo1() {
        assertArrayEquals(new int[] { 1, 3, 6, 10 }, SumArray1d.runningSum(new int[] { 1, 2, 3, 4 }));
    }

    @Test
    void ejemplo2() {
        assertArrayEquals(new int[] { 1, 2, 3, 4, 5 }, SumArray1d.runningSum(new int[] { 1, 1, 1, 1, 1 }));
    }

    @Test
    void ejemplo3() {
        assertArrayEquals(new int[] { 3, 4, 6, 16, 17 }, SumArray1d.runningSum(new int[] { 3, 1, 2, 10, 1 }));
    }

    // Casos borde según las restricciones

    @Test
    void unSoloElemento() {
        assertArrayEquals(new int[] { 7 }, SumArray1d.runningSum(new int[] { 7 }));
    }

    @Test
    void negativos() {
        assertArrayEquals(new int[] { -1, -3, -6 }, SumArray1d.runningSum(new int[] { -1, -2, -3 }));
    }

    @Test
    void positivosYNegativos() {
        assertArrayEquals(new int[] { 5, 0, 3, -4 }, SumArray1d.runningSum(new int[] { 5, -5, 3, -7 }));
    }

    @Test
    void ceros() {
        assertArrayEquals(new int[] { 0, 0, 0 }, SumArray1d.runningSum(new int[] { 0, 0, 0 }));
    }

    @Test
    void largoMaximoConValorMaximo() {
        // La suma llega a 10^9, que todavía entra en un int
        int[] nums = new int[1000];
        Arrays.fill(nums, 1_000_000);

        int[] expected = new int[1000];
        for (int i = 0; i < expected.length; i++) {
            expected[i] = 1_000_000 * (i + 1);
        }

        assertArrayEquals(expected, SumArray1d.runningSum(nums));
    }

    @Test
    void largoMaximoConValorMinimo() {
        // La suma llega a -10^9, que todavía entra en un int
        int[] nums = new int[1000];
        Arrays.fill(nums, -1_000_000);

        int[] expected = new int[1000];
        for (int i = 0; i < expected.length; i++) {
            expected[i] = -1_000_000 * (i + 1);
        }

        assertArrayEquals(expected, SumArray1d.runningSum(nums));
    }
}
