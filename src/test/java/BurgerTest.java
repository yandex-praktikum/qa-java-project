import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.mockito.Mockito;
import org.assertj.core.api.SoftAssertions;

import praktikum.Bun;
import praktikum.Burger;
import praktikum.Database;
import praktikum.Ingredient;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerTest {


    private static final float PRICE_PRECISION = 0.01f;

    private final List<Ingredient> ingredientsToAdd;
    private final float expectedPrice;

    public BurgerTest(List<Ingredient> ingredientsToAdd, float expectedPrice) {
        this.ingredientsToAdd = ingredientsToAdd;
        this.expectedPrice = expectedPrice;
    }


    @Test
    public void testBurgerScenario() {
        Database db = new Database();
        Burger burger = new Burger();
        burger.setBuns(db.availableBuns().get(0)); // фиксированная булочка


        for (Ingredient ingredient : ingredientsToAdd) {
            burger.addIngredient(ingredient);
        }

        SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(burger.getPrice());
            assertEquals(expectedPrice, burger.getPrice(), PRICE_PRECISION);


            String receipt = burger.getReceipt();
            String expectedReceipt = createExpectedReceipt(burger, db.availableBuns().get(0), ingredientsToAdd);
            soft.assertThat(receipt).isEqualTo(expectedReceipt);
        });
    }



    @Test
    public void testSetBuns_withMock() {
        Bun mockBun = Mockito.mock(Bun.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun);
    }

    @Test
    public void testAddIngredient_size() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIngredient = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testRemoveIngredient_logic() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIng1 = Mockito.mock(Ingredient.class);
        Ingredient mockIng2 = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(mockIng1);
        burger.addIngredient(mockIng2);
        burger.removeIngredient(0);

        SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(burger.ingredients.size()).isEqualTo(1);
            soft.assertThat(burger.ingredients.get(0)).isEqualTo(mockIng2);
        });
    }

    @Test
    public void testMoveIngredient_logic() {
        Bun mockBun = Mockito.mock(Bun.class);
        Ingredient mockIng1 = Mockito.mock(Ingredient.class);
        Ingredient mockIng2 = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.setBuns(mockBun);
        burger.addIngredient(mockIng1);
        burger.addIngredient(mockIng2);
        burger.moveIngredient(0, 1);

        SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(burger.ingredients.get(0)).isEqualTo(mockIng2);
            soft.assertThat(burger.ingredients.get(1)).isEqualTo(mockIng1);
        });
    }


    private String createExpectedReceipt(Burger burger, Bun bun, List<Ingredient> ingredients) {
        StringBuilder expected = new StringBuilder();
        expected.append(String.format("(==== %s ====)%n", bun.getName()));

        for (Ingredient ingredient : ingredients) {
            expected.append(String.format("= %s %s =%n",
                    ingredient.getType().toString().toLowerCase(),
                    ingredient.getName()));
        }

        expected.append(String.format("(==== %s ====)%n%nPrice: %f%n",
                bun.getName(), burger.getPrice()));

        return expected.toString();
    }


    @Parameters
    public static Collection<Object[]> data() {
        Database db = new Database();
        List<Bun> buns = db.availableBuns();
        List<Ingredient> allIngredients = db.availableIngredients();

        return Arrays.asList(
                new Object[]{
                        Arrays.asList(allIngredients.get(0), allIngredients.get(1), allIngredients.get(2)),
                        calculateTotalPrice(buns.get(0).getPrice(), allIngredients.get(0).getPrice(),
                                allIngredients.get(1).getPrice(), allIngredients.get(2).getPrice())
                },

                new Object[]{
                        Arrays.asList(allIngredients.get(3), allIngredients.get(4)),
                        calculateTotalPrice(buns.get(0).getPrice(), allIngredients.get(3).getPrice(),
                                allIngredients.get(4).getPrice())
                },

                new Object[]{
                        Arrays.asList(allIngredients.get(5)),
                        calculateTotalPrice(buns.get(0).getPrice(), allIngredients.get(5).getPrice())
                }
        );
    }


    private static float calculateTotalPrice(float bunPrice, float... ingredientPrices) {
        float total = bunPrice * 2; // две булочки
        for (float price : ingredientPrices) {
            total += price;
        }
        return total;
    }
}