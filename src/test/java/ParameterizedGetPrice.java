import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

@RunWith(Parameterized.class)
public class ParameterizedGetPrice {
    private final float bunPrice;
    private final float ingredientPrice;
    private final float expectedPrice;

    public ParameterizedGetPrice(float bunPrice, float ingredientPrice, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters

    public static Object[][] data() {
        return new Object[][] {
                {100f, 100f, 300f},
                {0f, 0f, 0f},
                {0f, 100f, 100f},
                {100f, 0f, 200f},
                {300.0f, 200.0f, 800.0f},
        };
    }


    @Test
    public void checkGetPrice() {
        Bun bun = new Bun("black bun", bunPrice);
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "cutlet", ingredientPrice);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        Assert.assertEquals(expectedPrice, burger.getPrice(), 0);
    }

}