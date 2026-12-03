package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTests {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    public void getTypeReturnsTypeFromConstructor(IngredientType type) {
        Ingredient ingredient = new Ingredient(type, "cutlet", 100);

        assertEquals(type, ingredient.getType());
    }

    @ParameterizedTest
    @CsvSource({
            "hot sauce, 100",
            "cutlet, 300.5"
    })
    public void getNameAndGetPriceReturnValuesFromConstructor(String name, float price) {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, name, price);

        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice(), 0.001f);
    }
}
