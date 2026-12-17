package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerPriceTest {

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    private final float bunPrice;
    private final float ingredientPrice;
    private final int ingredientCount;
    private final float expectedPrice;

    public BurgerPriceTest(float bunPrice, float ingredientPrice, int ingredientCount, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.ingredientCount = ingredientCount;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "цена булочки: {0}, цена ингредиента: {1}, количество: {2}, итог: {3}")
    public static Object[][] getPriceData() {
        return new Object[][] {
                {100.0f, 50.0f, 0, 200.0f},
                {100.0f, 50.0f, 1, 250.0f},
                {100.0f, 50.0f, 2, 300.0f},
                {50.0f, 25.0f, 3, 175.0f},
                {88.0f, 150.5f, 1, 326.5f}
        };
    }

    @Test
    public void getPriceCalculatesCorrectTotal() {
        when(bun.getPrice()).thenReturn(bunPrice);
        when(ingredient.getPrice()).thenReturn(ingredientPrice);

        Burger burger = new Burger();
        burger.setBuns(bun);
        for (int i = 0; i < ingredientCount; i++) {
            burger.addIngredient(ingredient);
        }

        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }
}
