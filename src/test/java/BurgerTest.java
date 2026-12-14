import org.assertj.core.api.Assertions;
import org.junit.Test;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;

public class BurgerTest {

    // Оставляем только цены — это настоящие «магические числа»
    private static final float SPECIAL_BUN_PRICE = 150f;
    private static final float MAGIC_CHEESE_PRICE = 75f;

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
    public void getReceiptShouldContainTopBunLine() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);

        Mockito.when(mockBun.getName()).thenReturn("Special Bun");
        Mockito.when(mockBun.getPrice()).thenReturn(SPECIAL_BUN_PRICE);

        Mockito.when(mockIngredient.getName()).thenReturn("Dummy Ingredient");
        Mockito.when(mockIngredient.getPrice()).thenReturn(0f);
        Mockito.when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();

        Assertions.assertThat(receipt).contains("(==== Special Bun ====)");
    }

    @Test
    public void getReceiptShouldContainIngredientLine() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);

        Mockito.when(mockBun.getName()).thenReturn("Special Bun");
        Mockito.when(mockBun.getPrice()).thenReturn(SPECIAL_BUN_PRICE);

        Mockito.when(mockIngredient.getName()).thenReturn("Magic Cheese");
        Mockito.when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(mockIngredient.getPrice()).thenReturn(MAGIC_CHEESE_PRICE);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();

        Assertions.assertThat(receipt).contains("= filling Magic Cheese =");
    }

    @Test
    public void getReceiptShouldContainBottomBunLine() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);

        Mockito.when(mockBun.getName()).thenReturn("Special Bun");
        Mockito.when(mockBun.getPrice()).thenReturn(SPECIAL_BUN_PRICE);

        Mockito.when(mockIngredient.getName()).thenReturn("Dummy Ingredient");
        Mockito.when(mockIngredient.getPrice()).thenReturn(0f);
        Mockito.when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();

        Assertions.assertThat(receipt).contains("(==== Special Bun ====)");
    }

    @Test
    public void getReceiptShouldShowCorrectTotalPrice() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);

        Mockito.when(mockBun.getName()).thenReturn("Special Bun");
        Mockito.when(mockBun.getPrice()).thenReturn(SPECIAL_BUN_PRICE);

        Mockito.when(mockIngredient.getName()).thenReturn("Magic Cheese");
        Mockito.when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(mockIngredient.getPrice()).thenReturn(MAGIC_CHEESE_PRICE);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();

        Assertions.assertThat(receipt).contains("Price: 375");
    }
}