package arrays;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ContainsDuplicatesTests {

    // Ejemplos del enunciado

    @Test
    void ejemplo1() {
        assertTrue(new ContainsDuplicates().containsDuplicate(new int[] { 1, 2, 3, 1 }));
    }

    @Test
    void ejemplo2() {
        assertFalse(new ContainsDuplicates().containsDuplicate(new int[] { 1, 2, 3, 4 }));
    }

    @Test
    void ejemplo3() {
        assertTrue(new ContainsDuplicates().containsDuplicate(new int[] { 1, 1, 1, 3, 3, 4, 3, 2, 4, 2 }));
    }

    // Casos borde según las restricciones

    @Test
    void unSoloElemento() {
        assertFalse(new ContainsDuplicates().containsDuplicate(new int[] { 1 }));
    }

    @Test
    void duplicadosNoContiguos() {
        assertTrue(new ContainsDuplicates().containsDuplicate(new int[] { 5, 1, 2, 3, 5 }));
    }

    @Test
    void duplicadoAlFinal() {
        assertTrue(new ContainsDuplicates().containsDuplicate(new int[] { 1, 2, 3, 4, 4 }));
    }

    @Test
    void opuestosNoSonDuplicados() {
        assertFalse(new ContainsDuplicates().containsDuplicate(new int[] { -1, 1, 0 }));
    }

    @Test
    void valoresExtremos() {
        assertFalse(new ContainsDuplicates().containsDuplicate(new int[] { -1_000_000_000, 1_000_000_000 }));
    }

    @Test
    void largoMaximoSinDuplicados() {
        int[] nums = new int[100_000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }

        assertFalse(new ContainsDuplicates().containsDuplicate(nums));
    }

    @Test
    void largoMaximoConUnDuplicadoAlFinal() {
        int[] nums = new int[100_000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }
        nums[nums.length - 1] = 0;

        assertTrue(new ContainsDuplicates().containsDuplicate(nums));
    }
}
