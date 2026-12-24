package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    @DisplayName("getType() should return ingredient type for every enum value")
    public void testGetType(IngredientType type) {
        Ingredient ingredient = new Ingredient(type, "test ingredient", 150.0F);
        assertEquals(type, ingredient.getType());
    }

    @Test
    @DisplayName("getName() should return ingredient name")
    public void testGetName() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0F);
        assertEquals("hot sauce", ingredient.getName());
    }

    @Test
    @DisplayName("getPrice() should return ingredient price")
    public void testGetPrice() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "cutlet", 250.5F);
        assertEquals(250.5F, ingredient.getPrice(), 0.0001F);
    }
}