package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerTest {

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

    public BurgerTest(float bunPrice, float ingredientPrice, int ingredientCount, float expectedPrice) {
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

    @Test
    public void setBunsSetsBun() {
        Burger burger = new Burger();
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void addIngredientAddsIngredientToList() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void addIngredientIncreasesListSize() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientEmptiesList() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientPutsSecondIngredientFirst() {
        Ingredient first = mock(Ingredient.class);
        Ingredient second = mock(Ingredient.class);

        Burger burger = new Burger();
        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.moveIngredient(0, 1);

        assertEquals(second, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientPutsFirstIngredientSecond() {
        Ingredient first = mock(Ingredient.class);
        Ingredient second = mock(Ingredient.class);

        Burger burger = new Burger();
        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.moveIngredient(0, 1);

        assertEquals(first, burger.ingredients.get(1));
    }

    @Test
    public void getReceiptContainsBunLine() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0f);
        when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient.getName()).thenReturn("hot sauce");
        when(ingredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        assertTrue(burger.getReceipt().contains("(==== black bun ====)"));
    }

    @Test
    public void getReceiptContainsIngredientLine() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0f);
        when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient.getName()).thenReturn("hot sauce");
        when(ingredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        assertTrue(burger.getReceipt().contains("= sauce hot sauce ="));
    }

    @Test
    public void getReceiptContainsTotalPrice() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0f);
        when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient.getName()).thenReturn("hot sauce");
        when(ingredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        assertTrue(burger.getReceipt().contains("Price: 250,000000"));
    }
}
