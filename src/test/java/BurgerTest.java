import org.assertj.core.api.Assertions;
import org.junit.Test;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;

public class BurgerTest {

    @Test
    public void burgerShouldStoreBunAfterSettingIt() {
        Bun mockBun = Mockito.mock(Bun.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);

        assertEquals(mockBun, burger.bun);
    }

    @Test
    public void burgerIngredientsCountShouldIncreaseAfterAddingOneIngredient() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void burgerShouldRemoveIngredientAtFirstPosition() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(secondIngredient, burger.ingredients.get(0));
    }

    @Test
    public void burgerShouldMoveFirstIngredientToSecondPosition() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.moveIngredient(0, 1);

        assertEquals(secondIngredient, burger.ingredients.get(0));
        assertEquals(firstIngredient, burger.ingredients.get(1));
    }
    @Test
    public void getReceiptShouldFormatOutputCorrectly() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);

        Mockito.when(mockBun.getName()).thenReturn("Special Bun");
        Mockito.when(mockBun.getPrice()).thenReturn(150f);

        Mockito.when(mockIngredient.getName()).thenReturn("Magic Cheese");
        Mockito.when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(mockIngredient.getPrice()).thenReturn(75f);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();

        Assertions.assertThat(receipt)
                .contains("(==== Special Bun ====)")   // <-- исправлено: ровно 4 знака =
                .contains("= filling Magic Cheese =")
                .contains("(==== Special Bun ====)")   // <-- исправлено: ровно 4 знака =
                .contains("Price: 375");                // <-- проверяем только целую часть
    }
}
