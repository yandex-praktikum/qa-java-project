package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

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

