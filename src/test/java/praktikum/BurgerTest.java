package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BurgerTest {

    @Test
    public void shouldSetBuns() {
        Burger burger = new Burger();
        Bun bun = new Bun("Краторная булка N-200i", 100);

        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @Test
    public void shouldAddIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);

        burger.addIngredient(ingredient);

        assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void shouldRemoveIngredient() {
        Burger burger = new Burger();
        Ingredient firstIngredient = new Ingredient(IngredientType.SAUCE, "Соус с шипами", 50);
        Ingredient secondIngredient = new Ingredient(IngredientType.FILLING, "Мясо бессмертных моллюсков", 100);

        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertEquals(secondIngredient, burger.ingredients.get(0));
    }
}
