package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IngredientTypeTests {

    @Test
    public void valuesReturnsSauceAndFillingInOrder() {
        IngredientType[] types = IngredientType.values();

        assertEquals(2, types.length);
        assertEquals(IngredientType.SAUCE, types[0]);
        assertEquals(IngredientType.FILLING, types[1]);
    }

    @Test
    public void valueOfReturnsTypeByItsName() {
        assertEquals(IngredientType.SAUCE, IngredientType.valueOf("SAUCE"));
        assertEquals(IngredientType.FILLING, IngredientType.valueOf("FILLING"));
    }

    @Test
    public void valueOfWithUnknownNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> IngredientType.valueOf("KETCHUP"));
    }
}
