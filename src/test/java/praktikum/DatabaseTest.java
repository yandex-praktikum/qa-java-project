package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DatabaseTest {

    private Database database;

    @BeforeEach
    void setUp() {
        database = new Database();
    }

    @Test
    void availableBunsReturnsCorrectBuns() {
        List<Bun> buns = database.availableBuns();

        assertEquals(3, buns.size());

        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100.0f, buns.get(0).getPrice());

        assertEquals("white bun", buns.get(1).getName());
        assertEquals(200.0f, buns.get(1).getPrice());

        assertEquals("red bun", buns.get(2).getName());
        assertEquals(300.0f, buns.get(2).getPrice());
    }

    @Test
    void availableIngredientsReturnsCorrectIngredients() {
        List<Ingredient> ingredients = database.availableIngredients();

        assertEquals(6, ingredients.size());

        checkIngredient(ingredients.get(0),
                IngredientType.SAUCE, "hot sauce", 100.0f);

        checkIngredient(ingredients.get(1),
                IngredientType.SAUCE, "sour cream", 200.0f);

        checkIngredient(ingredients.get(2),
                IngredientType.SAUCE, "chili sauce", 300.0f);

        checkIngredient(ingredients.get(3),
                IngredientType.FILLING, "cutlet", 100.0f);

        checkIngredient(ingredients.get(4),
                IngredientType.FILLING, "dinosaur", 200.0f);

        checkIngredient(ingredients.get(5),
                IngredientType.FILLING, "sausage", 300.0f);
    }

    private void checkIngredient(Ingredient ingredient,
                                 IngredientType type,
                                 String name,
                                 float price) {
        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice());
    }
}
