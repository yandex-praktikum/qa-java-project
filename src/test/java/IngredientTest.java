import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Database;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTest {
    @Parameterized.Parameters(name = "{1}")
    public static Object[][] ingredients() {
        var items = new Database().availableIngredients();
        return new Object[][] {
            {items.get(0), "hot sauce", 100f, IngredientType.SAUCE},
            {items.get(3), "cutlet", 100f, IngredientType.FILLING},
            {items.get(5), "sausage", 300f, IngredientType.FILLING}
        };
    }

    private final Ingredient item;
    private final String name;
    private final float price;
    private final IngredientType type;

    public IngredientTest(Ingredient item, String name, float price, IngredientType type) {
        this.item = item;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    @Test
    public void returnsName() {
        assertEquals(name, item.getName());
    }

    @Test
    public void returnsPrice() {
        assertEquals(price, item.getPrice(), 0f);
    }

    @Test
    public void returnsType() {
        assertEquals(type, item.getType());
    }
}
