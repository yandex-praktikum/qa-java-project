package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient firstIngredient;

    @Mock
    private Ingredient secondIngredient;

    @Test
    @DisplayName("setBuns() should set bun field")
    public void testSetBuns() {
        Burger burger = new Burger();
        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @Test
    @DisplayName("addIngredient() should add ingredient to list")
    public void testAddIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(firstIngredient);

        assertEquals(1, burger.ingredients.size());
        assertEquals(firstIngredient, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("removeIngredient() should remove ingredient by index")
    public void testRemoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(secondIngredient, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("moveIngredient() should reorder ingredients")
    public void testMoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.moveIngredient(0, 1);

        assertEquals(secondIngredient, burger.ingredients.get(0));
        assertEquals(firstIngredient, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("getPrice() should return double bun price plus ingredients prices")
    public void testGetPrice() {
        when(bun.getPrice()).thenReturn(100.0F);
        when(firstIngredient.getPrice()).thenReturn(50.0F);
        when(secondIngredient.getPrice()).thenReturn(75.5F);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        float actualPrice = burger.getPrice();

        assertEquals(325.5F, actualPrice, 0.0001F);
        verify(bun).getPrice();
        verify(firstIngredient).getPrice();
        verify(secondIngredient).getPrice();
    }

    @Test
    @DisplayName("getReceipt() should format buns, ingredients and total price")
    public void testGetReceipt() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0F);

        when(firstIngredient.getType()).thenReturn(IngredientType.SAUCE);
        when(firstIngredient.getName()).thenReturn("hot sauce");
        when(firstIngredient.getPrice()).thenReturn(100.0F);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);

        String expectedPrice = String.format("%f", 300.0F);
        String expectedReceipt = String.format(
                "(==== black bun ====)%n" +
                        "= sauce hot sauce =%n" +
                        "(==== black bun ====)%n" +
                        "%nPrice: %s%n",
                expectedPrice
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}