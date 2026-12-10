package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @Test
    public void setBunsSetsBun() {
        Burger burger = new Burger();
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void addIngredientAddsIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        assertEquals(1, burger.ingredients.size());
        assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientRemovesIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientMovesIngredient() {
        Burger burger = new Burger();
        Ingredient first = mock(Ingredient.class);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.moveIngredient(0, 1);
        assertEquals(second, burger.ingredients.get(0));
        assertEquals(first, burger.ingredients.get(1));
    }

    @Test
    public void getPriceReturnsBunPriceTwicePlusIngredients() {
        Burger burger = new Burger();
        when(bun.getPrice()).thenReturn(100.0f);
        when(ingredient.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);
        burger.addIngredient(ingredient);

        // 100 * 2 + 50 + 50 = 300
        assertEquals(300.0f, burger.getPrice(), 0.001f);
    }

    @Test
    public void getReceiptReturnsCorrectFormat() {
        Burger burger = new Burger();
        when(bun.getName()).thenReturn("black bun");
        when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient.getName()).thenReturn("hot sauce");
        when(bun.getPrice()).thenReturn(100.0f);
        when(ingredient.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("(==== black bun ====)"));
        assertTrue(receipt.contains("= sauce hot sauce ="));
        assertTrue(receipt.contains("Price: 250,000000"));
    }
}
