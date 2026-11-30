import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    private final String DEFAULT_NAME = "black bun";
    private final float DEFAULT_PRICE = 100.0f;


    @ParameterizedTest
    @DisplayName("getName возвращает переданное в конструктор значение")
    @NullAndEmptySource
    @ValueSource(strings = {"black bun", "red bun"})
    void getNameShouldReturnCorrectValue(String expectedName){
        Bun bun = new Bun(expectedName, DEFAULT_PRICE);
        assertEquals(expectedName, bun.getName(), "Название булочки не совпадает");
    }

    @ParameterizedTest
    @DisplayName("getPrice возвращает переданное в конструктор значение")
    @ValueSource(floats = {1255f, 988f, 0f})
    void getPriceShouldReturnCorrectValue(float expectedPrice){
        Bun bun = new Bun(DEFAULT_NAME, expectedPrice);
        assertEquals(expectedPrice, bun.getPrice(), "Цена булочки не совпадает");
    }
}
