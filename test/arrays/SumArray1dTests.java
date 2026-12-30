package arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class SumArray1dTests {

    private static void check(int[] expected, int[] nums) {
        assertArrayEquals(expected, SumArray1d.runningSum(nums));
    }

    // Ejemplos del enunciado

    @Test
    void ejemplo1() {
        check(new int[] { 1, 3, 6, 10 }, new int[] { 1, 2, 3, 4 });
    }

    @Test
    void ejemplo2() {
        check(new int[] { 1, 2, 3, 4, 5 }, new int[] { 1, 1, 1, 1, 1 });
    }

    @Test
    void ejemplo3() {
        check(new int[] { 3, 4, 6, 16, 17 }, new int[] { 3, 1, 2, 10, 1 });
    }

    // Casos borde según las restricciones

    @Test
    void unSoloElemento() {
        check(new int[] { 7 }, new int[] { 7 });
    }

    @Test
    void negativos() {
        check(new int[] { -1, -3, -6 }, new int[] { -1, -2, -3 });
    }

    @Test
    void positivosYNegativos() {
        check(new int[] { 5, 0, 3, -4 }, new int[] { 5, -5, 3, -7 });
    }

    @Test
    void ceros() {
        check(new int[] { 0, 0, 0 }, new int[] { 0, 0, 0 });
    }

    @Test
    void largoMaximoConValorMaximo() {
        checkConstante(1_000_000);
    }

    @Test
    void largoMaximoConValorMinimo() {
        checkConstante(-1_000_000);
    }

    // 1000 elementos iguales: la suma llega a ±10^9, que todavía entra en un int
    private static void checkConstante(int valor) {
        int[] nums = new int[1000];
        Arrays.fill(nums, valor);

        int[] expected = new int[1000];
        for (int i = 0; i < expected.length; i++) {
            expected[i] = valor * (i + 1);
        }

        check(expected, nums);
    }
}
