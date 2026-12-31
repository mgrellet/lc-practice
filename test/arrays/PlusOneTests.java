package arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

/**
 * La idea es sumar como en papel: se empieza por el último dígito (el de la
 * derecha) y se avanza hacia la izquierda solo mientras haya acarreo.
 */
public class PlusOneTests {

    // Ejemplos del enunciado

    // El último dígito es menor que 9: se le suma 1 y ya está terminado.
    @Test
    void ejemplo1() {
        assertArrayEquals(new int[] { 1, 2, 4 }, PlusOne.plusOne(new int[] { 1, 2, 3 }));
    }

    // Lo mismo con más dígitos: los de la izquierda no se tocan.
    @Test
    void ejemplo2() {
        assertArrayEquals(new int[] { 4, 3, 2, 2 }, PlusOne.plusOne(new int[] { 4, 3, 2, 1 }));
    }

    // Cada 9 pasa a 0 y acarrea 1 a la izquierda. Si el acarreo sobrevive al
    // primer dígito, hace falta un array un lugar más largo, que empieza con 1.
    @Test
    void ejemplo3() {
        assertArrayEquals(new int[] { 1, 0, 0, 0, 0 }, PlusOne.plusOne(new int[] { 9, 9, 9, 9 }));
    }

    // El caso más chico en el que el resultado es más largo que la entrada.
    @Test
    void ejemplo4() {
        assertArrayEquals(new int[] { 1, 0 }, PlusOne.plusOne(new int[] { 9 }));
    }

    // Casos borde

    // El acarreo avanza hasta el primer dígito que no es 9 y se detiene ahí.
    @Test
    void acarreoQueSeDetieneEnElMedio() {
        assertArrayEquals(new int[] { 1, 3, 0, 0 }, PlusOne.plusOne(new int[] { 1, 2, 9, 9 }));
    }

    // Un 9 que no está al final no cambia: el acarreo nunca llega hasta él.
    @Test
    void nueveQueNoSeToca() {
        assertArrayEquals(new int[] { 9, 9, 1 }, PlusOne.plusOne(new int[] { 9, 9, 0 }));
    }

    // Empieza con 9, pero el acarreo se detiene antes de pasar el primer dígito:
    // el resultado tiene el mismo largo que la entrada.
    @Test
    void empiezaConNueveYElAcarreoSeDetieneEnElMedio() {
        assertArrayEquals(new int[] { 9, 9, 0 }, PlusOne.plusOne(new int[] { 9, 8, 9 }));
    }

    // El acarreo llega hasta el segundo dígito y el primero queda igual.
    @Test
    void empiezaConNueveYElAcarreoLlegaAlSegundoDigito() {
        assertArrayEquals(new int[] { 9, 1, 0, 0 }, PlusOne.plusOne(new int[] { 9, 0, 9, 9 }));
    }

    // Empieza con 9 y no hay acarreo: solo cambia el último dígito.
    @Test
    void empiezaConNueveSinAcarreo() {
        assertArrayEquals(new int[] { 9, 9 }, PlusOne.plusOne(new int[] { 9, 8 }));
    }

    @Test
    void cero() {
        assertArrayEquals(new int[] { 1 }, PlusOne.plusOne(new int[] { 0 }));
    }

    // Con 100 dígitos el número no entra en un int ni en un long, así que no
    // sirve convertir el array a número: hay que trabajar dígito por dígito.
    @Test
    void cienNueves() {
        int[] digits = new int[100];
        Arrays.fill(digits, 9);

        int[] expected = new int[101];
        expected[0] = 1;

        assertArrayEquals(expected, PlusOne.plusOne(digits));
    }
}
