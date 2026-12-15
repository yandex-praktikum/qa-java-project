package praktikum;
 //update
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTests {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    private Burger burger;

    @BeforeEach
    public void setUp() {
        burger = new Burger();
        burger.setBuns(bun);
    }

    //  getPrice

    @Test
    public void getPriceWithoutIngredientsReturnsDoubleBunPrice() {
        when(bun.getPrice()).thenReturn(200f);

        assertEquals(400, burger.getPrice(), 0.001f);
        verify(bun).getPrice();
    }

    @ParameterizedTest
    @CsvSource({
            "100, 100, 300, 600",
            "200, 200, 200, 800",
            "50, 0, 0, 100"
    })
    public void getPriceWithIngredientsReturnsBunTwicePlusIngredients(
            float bunPrice, float saucePrice, float fillingPrice, float expected) {
        when(bun.getPrice()).thenReturn(bunPrice);
        when(sauce.getPrice()).thenReturn(saucePrice);
        when(filling.getPrice()).thenReturn(fillingPrice);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(expected, burger.getPrice(), 0.001f);
    }

    // getReceipt

    @Test
    public void getReceiptReturnsFormattedReceipt() {

        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(100f);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(300f);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String expected = String.format(
                "(==== black bun ====)%n" +
                "= sauce hot sauce =%n" +
                "= filling cutlet =%n" +
                "(==== black bun ====)%n" +
                "%n" +
                "Price: %f%n", 600f);

        assertEquals(expected, burger.getReceipt());
        verify(bun, times(2)).getName(); // булка печатается в чеке дважды: сверху и снизу
    }

    // removeIngredient

    @Test
    public void removeIngredientRemovesItFromBurger() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(filling, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientWithInvalidIndexThrows() {
        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(0));
    }

    //  moveIngredient

    @Test
    public void moveIngredientChangesOrderOfIngredients() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertEquals(filling, burger.ingredients.get(0));
        assertEquals(sauce, burger.ingredients.get(1));
    }
}
