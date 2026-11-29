import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    // Метод для генерации тестовых данных
    static Stream<Arguments> ingredients() {
        return Stream.of(
                Arguments.of(IngredientType.SAUCE, "hot sauce", 100f),
                Arguments.of(IngredientType.SAUCE, "sour cream", 200f),
                Arguments.of(IngredientType.FILLING, "cutlet", 100f),
                Arguments.of(IngredientType.FILLING, "dinosaur", 200f),
                Arguments.of(IngredientType.SAUCE, "", 88f),
                Arguments.of(IngredientType.SAUCE, null, 90f),
                Arguments.of(IngredientType.FILLING, "sausage", -300f),
                Arguments.of(IngredientType.FILLING, "cutlet", 0.00f)
        );
    }

    @ParameterizedTest
    @DisplayName("Ingredient возвращает корректные значения")
    @MethodSource("ingredients")
    void shouldReturnCorrectValuesWhenIngredientIsCreated(IngredientType expectedIngredientType, String expectedName, float expectedPrice) {
        Ingredient ingredient = new Ingredient(expectedIngredientType, expectedName, expectedPrice);

        assertEquals(expectedIngredientType, ingredient.getType(), "Тип ингредиентов не совпадает");
        assertEquals(expectedName, ingredient.getName(), "Название ингредиента не совпадает");
        assertEquals(expectedPrice, ingredient.getPrice(), "Цена не совпадает");
    }
}
