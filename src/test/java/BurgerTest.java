import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BurgerTest {

    private static Bun createMockBun(){

        Bun bun = mock(Bun.class);
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        return bun;
    }

    private static  Ingredient createMockSauce(){

        Ingredient sauce = mock(Ingredient.class);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(100f);
        return sauce;
    }

    private static Ingredient createMockFilling(){

        Ingredient filling = mock(Ingredient.class);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(100f);
        return filling;
    }

    static Stream<Arguments> burgerConfigurations(){
        return Stream.of(
                Arguments.of(createMockBun(), List.of(), 200f),
                Arguments.of(createMockBun(), List.of(createMockSauce()), 300f),
                Arguments.of(createMockBun(), List.of(createMockFilling(), createMockSauce()), 400f)
        );
    }

    @ParameterizedTest
    @DisplayName("Подсчет итоговой суммы бургера")
    @MethodSource("burgerConfigurations")
    void shouldCalculateCorrectBurgerPrice(Bun bun, List<Ingredient> ingredients, float expectedPrice){
        Burger burger = new Burger();
        burger.setBuns(bun);
        ingredients.forEach(burger::addIngredient);

        assertEquals(expectedPrice, burger.getPrice(), "Цена не совпадает");
        verify(bun).getPrice();
    }

    @Test
    @DisplayName("Удаление ингредиента по индексу")
    void shouldDeleteIngredient(){
        Burger burger = new Burger();
        Ingredient sauce = createMockSauce();
        Ingredient filling = createMockFilling();
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(2, burger.ingredients.size(), "Изначально должно быть 2 ингредиента");

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size(), "Количество ингредиентов не совпадает");
        assertEquals(filling, burger.ingredients.get(0), "Остался не тот ингредиент");
    }


    @Test
    @DisplayName("Должен сформироваться чек с данными о бургере")
    void shouldCreateReceipt(){
        Burger burger = new Burger();
        burger.setBuns(createMockBun());
        burger.addIngredient(createMockFilling());
        burger.addIngredient(createMockSauce());

        String expectedReceipt = String.format(
                "(==== black bun ====)%n" +
                "= filling cutlet =%n" +
                "= sauce hot sauce =%n" +
                "(==== black bun ====)%n" +
                "%nPrice: %f%n", 400f);

        assertEquals(expectedReceipt, burger.getReceipt(), "Неправильно сфорирован чек");
    }

    @Test
    @DisplayName("Перемещение ингредиента меняет порядок")
    void shouldChangeOrderWhenIngredientIsMoved() {
        Burger burger = new Burger();
        Ingredient sauce = createMockSauce();
        Ingredient filling = createMockFilling();
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertEquals(List.of(filling, sauce), burger.ingredients, "Неверный порядок ингредиентов");
    }



}
