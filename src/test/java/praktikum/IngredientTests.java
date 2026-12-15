package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTests {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    public void getTypeReturnsTypeFromConstructor(IngredientType type) {
        Ingredient ingredient = new Ingredient(type, "cutlet", 100);

        assertEquals(type, ingredient.getType());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "hot sauce",
            "cutlet"
    })
    public void getNameReturnsNameFromConstructor(String name) {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, name, 100);

        assertEquals(name, ingredient.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "100",
            "300.5"
    })
    public void getPriceReturnsPriceFromConstructor(float price) {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "cutlet", price);

        assertEquals(price, ingredient.getPrice(), 0.001f);
    }
}
