import org.junit.Test;
import praktikum.Burger;
import praktikum.Database;
import praktikum.Ingredient;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class BurgerTest {
    private final Database database = new Database();
    private final Burger burger = new Burger();
    private final Ingredient sauce = database.availableIngredients().get(0);
    private final Ingredient filling = database.availableIngredients().get(4);

    @Test
    public void addsIngredient() {
        burger.addIngredient(sauce);
        assertEquals(List.of(sauce), burger.ingredients);
    }

    @Test
    public void removesSelectedIngredient() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(1);
        assertEquals(List.of(sauce), burger.ingredients);
    }

    @Test
    public void movesIngredientAndPreservesBothItems() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.moveIngredient(1, 0);
        assertEquals(List.of(filling, sauce), burger.ingredients);
    }

    @Test
    public void chargesForTwoBunsAndEachIngredient() {
        burger.setBuns(database.availableBuns().get(0));
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertEquals(500f, burger.getPrice(), 0f);
    }

    @Test
    public void receiptListsIngredientsInOrderAndTotal() {
        burger.setBuns(database.availableBuns().get(0));
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        String expected = String.format("(==== black bun ====)%n"
                + "= sauce hot sauce =%n= filling dinosaur =%n"
                + "(==== black bun ====)%n%nPrice: %f%n", 500f);
        assertEquals(expected, burger.getReceipt());
    }
}
