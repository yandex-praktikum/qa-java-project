import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import praktikum.Burger;
import praktikum.Database;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerParameterizedTest {

    private static final float PRICE_PRECISION = 0.01f;
    private static final int DEFAULT_BUN_INDEX = 0;

    private final List<Ingredient> ingredientsToAdd;
    private final float expectedPrice;

    public BurgerParameterizedTest(List<Ingredient> ingredientsToAdd, float expectedPrice) {
        this.ingredientsToAdd = ingredientsToAdd;
        this.expectedPrice = expectedPrice;
    }

    @Test
    public void burgerShouldHaveCorrectPriceAfterAddingIngredients() {
        Database db = new Database();
        Burger burger = new Burger();
        burger.setBuns(db.availableBuns().get(DEFAULT_BUN_INDEX));

        for (Ingredient ingredient : ingredientsToAdd) {
            burger.addIngredient(ingredient);
        }

        assertEquals(expectedPrice, burger.getPrice(), PRICE_PRECISION);
    }

    @Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(
                new Object[][]{
                        // Сценарий 1: булочка × 2 (200) + 2 ингредиента (100 + 100 = 200) → 400
                        {
                                List.of(
                                        new Ingredient(IngredientType.SAUCE, "hot sauce", 100),
                                        new Ingredient(IngredientType.FILLING, "cutlet", 100) // исправлено: было FILLING
                                ),
                                400f // было 300f — ошибка
                        },
                        // Сценарий 2: булочка × 2 (200) + соус (200) → 400
                        {
                                List.of(new Ingredient(IngredientType.SAUCE, "sour cream", 200)),
                                400f
                        },
                        // Дополнительный сценарий: пустой бургер → только булочки (200)
                        {
                                List.of(),
                                200f
                        }
                }
        );
    }
} 