package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

public class BurgerTest {

    private Burger burger;

    @BeforeEach
    public void setup() {
        burger = new Burger();
    }

    @Test
    void setBuns() {

        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @Test

    void addIngredientToBurger() {

        Ingredient ingredient = mock(Ingredient.class);
        burger.addIngredient(ingredient);
        assertEquals(1, burger.ingredients.size());
        assertEquals(ingredient, burger.ingredients.get(0));

    }

    @Test
    void addIngredientToNotEmptyBurger() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        int sizeWithFirst = burger.ingredients.size();

        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);

        assertEquals(sizeWithFirst + 1, burger.ingredients.size());
        assertEquals(first, burger.ingredients.get(0));
        assertEquals(second, burger.ingredients.get(1));
    }

    @Test
    void removeIngredientFromEmptyListThrows() {

        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(0));
    }

    @Test

    void removeFirstIngredient() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);

        burger.removeIngredient(0);
        assertEquals(0, burger.ingredients.size());
    }

    @Test

    void removeIngredientFromMiddleOfList() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);
        Ingredient third = mock(Ingredient.class);
        burger.addIngredient(third);
        burger.removeIngredient(1);
        assertEquals(2, burger.ingredients.size());
        assertEquals(first, burger.ingredients.get(0));
        assertEquals(third, burger.ingredients.get(1));
    }

    @Test
    void removeLastIngredient() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);
        burger.removeIngredient(burger.ingredients.size() - 1);
        assertEquals(1, burger.ingredients.size());
        assertEquals(first, burger.ingredients.get(0));
    }

    @Test

    void removeIngredientMoreListSize() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);
        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(burger.ingredients.size()));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -2, -10})
    void removeIngredientWithNegativeIndexThrows(int index) {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(index));
    }

    @Test
    void moveIngredientInListWithTwoIngredients() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);

        burger.moveIngredient(0, 1);
        assertEquals(second, burger.ingredients.get(0));
        assertEquals(first, burger.ingredients.get(1));
    }

    @Test
    void moveIngredientFromLastToFirst() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);

        burger.moveIngredient(1, 0);
        assertEquals(first, burger.ingredients.get(1));
        assertEquals(second, burger.ingredients.get(0));
    }

    @Test
    void moveIngredientToTheSamePlace() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);

        burger.moveIngredient(0, 0);
        assertEquals(first, burger.ingredients.get(0));
        assertEquals(second, burger.ingredients.get(1));
    }

    @Test
    void moveIngredientToMiddleOfList() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(second);
        Ingredient third = mock(Ingredient.class);
        burger.addIngredient(third);

        burger.moveIngredient(0, 1);
        assertEquals(second, burger.ingredients.get(0));
        assertEquals(third, burger.ingredients.get(2));
        assertEquals(first, burger.ingredients.get(1));
    }

    @Test
    void moveIngredientFromInvalidIndex() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        assertThrows(IndexOutOfBoundsException.class, () -> burger.moveIngredient(1, 0));
    }

    @Test
    void moveIngredientToInvalidIndex() {

        Ingredient first = mock(Ingredient.class);
        burger.addIngredient(first);
        assertThrows(IndexOutOfBoundsException.class, () -> burger.moveIngredient(0, 1));
    }

    @Test
    void getBurgerPriceWithoutIngredientsReturnsDoublePrice() {

        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        assertEquals(20.00F, burger.getPrice());
    }

    @Test
    void getBurgerPriceWithOneIngredient() {

        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.SAUCE, "I1", 5.00F);
        burger.addIngredient(first);
        assertEquals(25.00F, burger.getPrice());
    }

    @Test
    void getBurgerPriceWithOtherIngredient() {
        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.FILLING, "F1", 7.00F);
        burger.addIngredient(first);

        assertEquals(27.00F, burger.getPrice());
    }

    @Test
    void getBurgerPriceWithThreeIngredients() {

        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.SAUCE, "I1", 5.00F);
        burger.addIngredient(first);
        Ingredient second = new Ingredient(IngredientType.SAUCE, "I2", 7.00F);
        burger.addIngredient(second);
        Ingredient third = new Ingredient(IngredientType.SAUCE, "I3", 8.00F);
        burger.addIngredient(third);

        assertEquals(40.00F, burger.getPrice());
    }

    @Test
    void getBurgerPriceWithoutBunReturnsNullPointerException() {

        assertThrows(NullPointerException.class, burger::getPrice);
    }

    @Test
    void getReceiptWithBunWithoutIngredient() {
        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        String expected = String.format(
                "(==== Bun1 ====)%n"
                        + "(==== Bun1 ====)%n"
                        + "%nPrice: 20,000000%n"
        );
        assertEquals(expected, burger.getReceipt());
    }

    @Test
    void getReceiptWithBunWithOneIngredient() {
        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.SAUCE, "I1", 5.00F);
        burger.addIngredient(first);

        String expected = String.format(
                "(==== Bun1 ====)%n"
                        + "= sauce I1 =%n"
                        + "(==== Bun1 ====)%n"
                        + "%nPrice: 25,000000%n"
        );

        assertEquals(expected, burger.getReceipt());

    }

    @Test
    void getReceiptWithBunWithOtherIngredient() {
        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.FILLING, "F1", 5.00F);
        burger.addIngredient(first);

        String expected = String.format(
                "(==== Bun1 ====)%n"
                        + "= filling F1 =%n"
                        + "(==== Bun1 ====)%n"
                        + "%nPrice: 25,000000%n"
        );

        assertEquals(expected, burger.getReceipt());

    }

    @Test
    void getReceiptWithBunWithTwoIngredients() {
        Bun bun = new Bun("Bun1", 10.00F);
        burger.setBuns(bun);
        Ingredient first = new Ingredient(IngredientType.SAUCE, "I1", 5.00F);
        burger.addIngredient(first);
        Ingredient second = new Ingredient(IngredientType.SAUCE, "I2", 7.00F);
        burger.addIngredient(second);

        String expected = String.format(
                "(==== Bun1 ====)%n"
                        + "= sauce I1 =%n"
                        + "= sauce I2 =%n"
                        + "(==== Bun1 ====)%n"
                        + "%nPrice: %f%n",
                32.0f
        );

        assertEquals(expected, burger.getReceipt());
    }

    @Test
    void getReceiptWithoutBun() {
        assertThrows(NullPointerException.class, burger::getReceipt);
    }

}
