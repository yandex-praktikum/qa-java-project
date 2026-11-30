import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    private static final IngredientType DEFAULT_TYPE = IngredientType.SAUCE;
    private static final String DEFAULT_NAME = "hot sauce";
    private static final float DEFAULT_PRICE = 100f;

    @ParameterizedTest
    @DisplayName("getType возвращает переданное в конструктор значение")
    @EnumSource(IngredientType.class)
    void getTypeShouldReturnIngredientType(IngredientType expectedType){
        Ingredient ingredient = new Ingredient(expectedType, DEFAULT_NAME, DEFAULT_PRICE);
        assertEquals(expectedType, ingredient.getType(), "Тип ингредиентов не совпадает");
    }

    @ParameterizedTest
    @DisplayName("getName возвращает переданное в конструктор значение")
    @NullAndEmptySource
    @ValueSource(strings = {"cutlet", "dinosaur"})
    void getNameShouldReturnIngredientName(String expectedName){
        Ingredient ingredient = new Ingredient(DEFAULT_TYPE, expectedName, DEFAULT_PRICE);
        assertEquals(expectedName, ingredient.getName(),"Название ингредиента не совпадает");
    }


    @ParameterizedTest
    @DisplayName("getPrice возвращает переданное в конструктор значение")
    @ValueSource(floats = {1255f, 988f, 0f})
    void getPriceShouldReturnIngredientPrice(float expectedPrice){
        Ingredient ingredient = new Ingredient(DEFAULT_TYPE, DEFAULT_NAME, expectedPrice);
        assertEquals(expectedPrice, ingredient.getPrice(), "Цена не совпадает");
    }


}
