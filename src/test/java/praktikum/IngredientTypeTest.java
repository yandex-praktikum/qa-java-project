package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class IngredientTypeTest {

    @Test
    void valuesReturnsCorrectIngredientTypes() {
        IngredientType[] expectedTypes = {
                IngredientType.SAUCE,
                IngredientType.FILLING
        };

        assertArrayEquals(expectedTypes, IngredientType.values());
    }
}
