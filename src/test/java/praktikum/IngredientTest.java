package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    private Ingredient ingredient;

    @BeforeEach
    void setUp() {
        ingredient = new Ingredient(IngredientType.SAUCE, "I1", 5.00F);
    }

    @Test
    void getPriceReturnsPrice() {

        assertEquals(5.00F, ingredient.getPrice());
    }

    @Test
    void getNameReturnsName() {
        assertEquals("I1", ingredient.getName());
    }

    @Test
    void getTypeReturnsType() {
        assertEquals(IngredientType.SAUCE, ingredient.getType());
    }
}
