package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    @Mock
    Bun bun;

    // Источник данных для параметризованного теста
    static Stream<Arguments> burgerPriceData() {
        return Stream.of(
                Arguments.of(100f, 50f, 250f),
                Arguments.of(150f, 80f, 380f),
                Arguments.of(200f, 100f, 500f)
        );
    }

    @Test
    public void shouldSetBuns() {
        Burger burger = new Burger();
        Bun bun = new Bun("Краторная булка N-200i", 100);

        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @Test
    public void shouldAddIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);

        burger.addIngredient(ingredient);

        assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void shouldRemoveIngredient() {
        Burger burger = new Burger();
        Ingredient firstIngredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);
        Ingredient secondIngredient = new Ingredient(IngredientType.FILLING, "Мясо бессмертных моллюсков", 100);

        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertEquals(secondIngredient, burger.ingredients.get(0));
    }

    // Проверка перемещения ингредиента на новую позицию в списке
    @Test
    public void shouldMoveIngredient() {
        Burger burger = new Burger();
        Ingredient firstIngredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);
        Ingredient secondIngredient = new Ingredient(IngredientType.FILLING, "Мясо бессмертных моллюсков", 100);
        Ingredient thirdIngredient = new Ingredient(IngredientType.FILLING, "Сыр с астероидной плесенью", 30);

        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.addIngredient(thirdIngredient);

        burger.moveIngredient(0, 2);

        assertEquals(secondIngredient, burger.ingredients.get(0));
        assertEquals(thirdIngredient, burger.ingredients.get(1));
        assertEquals(firstIngredient, burger.ingredients.get(2));
    }

    // Проверка расчёта общей стоимости бургера
    @ParameterizedTest
    @MethodSource("burgerPriceData")
    public void shouldCalculateBurgerPrice(float bunPrice, float ingredientPrice, float expectedPrice) {
        Burger burger = new Burger();
        Bun bun = new Bun("Краторная булка N-200i", bunPrice);
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", ingredientPrice);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        float actual = burger.getPrice();

        assertEquals(expectedPrice, actual);
    }

    @Test
    public void shouldReturnBurgerReceipt() {
        Burger burger = new Burger();

        when(bun.getName()).thenReturn("Краторная булка N-200i");
        when(bun.getPrice()).thenReturn(100f);

        Ingredient firstIngredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);
        Ingredient secondIngredient = new Ingredient(IngredientType.FILLING, "Мясо бессмертных моллюсков", 100);

        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        String actual = burger.getReceipt();

        assertTrue(actual.contains("Краторная булка N-200i"));
        assertTrue(actual.contains("sauce Соус с шипами"));
        assertTrue(actual.contains("filling Мясо бессмертных моллюсков"));
        assertTrue(actual.contains("Price: 350,000000"));
    }
}
