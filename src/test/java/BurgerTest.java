import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient ingredientMock1;
    @Mock
    private Ingredient ingredientMock2;

    @InjectMocks
    private Burger burger;

    @Test
    public void testSetBuns() {
        burger.setBuns(bunMock);
        assertEquals(bunMock, burger.bun);
    }

    @Test
    public void testAddIngredient() {
        burger.addIngredient(ingredientMock1);
        assertEquals(1, burger.ingredients.size());
        assertEquals(ingredientMock1, burger.ingredients.get(0));
    }

    @Test
    public void testRemoveIngredient() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);
        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(ingredientMock2, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredient() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);
        burger.moveIngredient(0, 1);

        assertEquals(ingredientMock2, burger.ingredients.get(0));
        assertEquals(ingredientMock1, burger.ingredients.get(1));
    }

    @Test
    public void testGetPrice_withBunAndIngredients() {
        float bunPrice = 50.0f;
        float ingPrice1 = 30.0f;
        float ingPrice2 = 20.0f;


        when(bunMock.getPrice()).thenReturn(bunPrice);
        when(ingredientMock1.getPrice()).thenReturn(ingPrice1);
        when(ingredientMock2.getPrice()).thenReturn(ingPrice2);

        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        float expectedPrice = bunPrice * 2 + ingPrice1 + ingPrice2;
        assertEquals(expectedPrice, burger.getPrice(), 0.01f);
    }

    @Test
    public void testGetReceipt_format() {
        String bunName = "Sesame";
        String ingName1 = "Beef";
        String ingName2 = "Lettuce";


        when(bunMock.getName()).thenReturn(bunName);
        when(bunMock.getPrice()).thenReturn(50.0f);

        when(ingredientMock1.getName()).thenReturn(ingName1);
        when(ingredientMock1.getType()).thenReturn(praktikum.IngredientType.FILLING);

        when(ingredientMock2.getName()).thenReturn(ingName2);
        when(ingredientMock2.getType()).thenReturn(praktikum.IngredientType.FILLING);

        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        String receipt = burger.getReceipt();

        System.out.println("=== РЕАЛЬНЫЙ ЧЕК ===");
        System.out.println(receipt);
        System.out.println("====================");


        String expectedReceipt = String.format(
                "(==== %s ====)%n" +
                        "= filling %s =%n" +
                        "= filling %s =%n" +
                        "(==== %s ====)%n" +
                        "%nPrice: %f%n",
                bunName, ingName1, ingName2, bunName, burger.getPrice()
        );

        assertEquals(expectedReceipt, receipt);
    }
}