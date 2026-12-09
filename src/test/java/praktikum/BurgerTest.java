package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BurgerTest {

    private Burger burger;
    private Bun bun;
    private Ingredient sauce;
    private Ingredient filling;

    @BeforeEach
    void setUp() {
        burger = new Burger();
        bun = mock(Bun.class);
        sauce = mock(Ingredient.class);
        filling = mock(Ingredient.class);
    }

    @Test
    void setBunsSetsCorrectBun() {
        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    void addIngredientAddsIngredientsInCorrectOrder() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(List.of(sauce, filling), burger.ingredients);
    }

    @Test
    void removeIngredientRemovesCorrectIngredient() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals(List.of(filling), burger.ingredients);
    }

    @Test
    void moveIngredientChangesIngredientsOrder() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertEquals(List.of(filling, sauce), burger.ingredients);
    }

    @Test
    void getPriceReturnsCorrectPriceWithoutIngredients() {
        when(bun.getPrice()).thenReturn(100.0f);
        burger.setBuns(bun);

        assertEquals(200.0f, burger.getPrice());
    }

    @Test
    void getPriceReturnsCorrectPriceWithIngredients() {
        when(bun.getPrice()).thenReturn(100.0f);
        when(sauce.getPrice()).thenReturn(25.0f);
        when(filling.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(275.0f, burger.getPrice());
    }

    @Test
    void getReceiptReturnsCorrectReceipt() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0f);

        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(25.0f);

        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cheese");
        when(filling.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String expectedReceipt = String.format(
                "(==== black bun ====)%n" +
                        "= sauce hot sauce =%n" +
                        "= filling cheese =%n" +
                        "(==== black bun ====)%n" +
                        "%nPrice: %f%n", 275.0f);

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}
