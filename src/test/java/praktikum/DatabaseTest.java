package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DatabaseTest {

    private Database database;

    @BeforeEach
    public void setUp() {
        database = new Database();
    }

    @Test
    @DisplayName("availableBuns() should return all seeded buns in expected order")
    public void testAvailableBuns() {
        List<Bun> buns = database.availableBuns();

        assertNotNull(buns);
        assertFalse(buns.isEmpty());
        assertEquals(3, buns.size());

        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100.0F, buns.get(0).getPrice(), 0.0001F);

        assertEquals("white bun", buns.get(1).getName());
        assertEquals(200.0F, buns.get(1).getPrice(), 0.0001F);

        assertEquals("red bun", buns.get(2).getName());
        assertEquals(300.0F, buns.get(2).getPrice(), 0.0001F);
    }

    @Test
    @DisplayName("availableIngredients() should return all seeded sauces and fillings")
    public void testAvailableIngredients() {
        List<Ingredient> ingredients = database.availableIngredients();

        assertNotNull(ingredients);
        assertFalse(ingredients.isEmpty());
        assertEquals(6, ingredients.size());

        assertEquals(IngredientType.SAUCE, ingredients.get(0).getType());
        assertEquals("hot sauce", ingredients.get(0).getName());
        assertEquals(100.0F, ingredients.get(0).getPrice(), 0.0001F);

        assertEquals(IngredientType.SAUCE, ingredients.get(1).getType());
        assertEquals("sour cream", ingredients.get(1).getName());
        assertEquals(200.0F, ingredients.get(1).getPrice(), 0.0001F);

        assertEquals(IngredientType.SAUCE, ingredients.get(2).getType());
        assertEquals("chili sauce", ingredients.get(2).getName());
        assertEquals(300.0F, ingredients.get(2).getPrice(), 0.0001F);

        assertEquals(IngredientType.FILLING, ingredients.get(3).getType());
        assertEquals("cutlet", ingredients.get(3).getName());
        assertEquals(100.0F, ingredients.get(3).getPrice(), 0.0001F);

        assertEquals(IngredientType.FILLING, ingredients.get(4).getType());
        assertEquals("dinosaur", ingredients.get(4).getName());
        assertEquals(200.0F, ingredients.get(4).getPrice(), 0.0001F);

        assertEquals(IngredientType.FILLING, ingredients.get(5).getType());
        assertEquals("sausage", ingredients.get(5).getName());
        assertEquals(300.0F, ingredients.get(5).getPrice(), 0.0001F);
    }
}