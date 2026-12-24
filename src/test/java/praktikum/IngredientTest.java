package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @Test
    public void shouldReturnIngredientType() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);

        IngredientType actual = ingredient.getType();
        IngredientType expected = IngredientType.SAUCE;

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnIngredientName() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);

        String actual = ingredient.getName();
        String expected = "Соус с шипами";

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnIngredientPrice() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);

        float actual = ingredient.getPrice();
        float expected = 50;

        assertEquals(expected, actual);
    }
}
