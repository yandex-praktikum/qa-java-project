package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientTest {

    private Ingredient ingredient;

    @BeforeEach
    void setUp() {
        ingredient = new Ingredient(
                IngredientType.FILLING, "cheese", 100.5f);
    }

    @Test
    void getNameReturnsCorrectName() {
        assertEquals("cheese", ingredient.getName());
    }

    @Test
    void getPriceReturnsCorrectPrice() {
        assertEquals(100.5f, ingredient.getPrice());
    }

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    void getTypeReturnsCorrectType(IngredientType type) {
        Ingredient ingredient = new Ingredient(type, "ingredient", 100);

        assertEquals(type, ingredient.getType());
    }
}
