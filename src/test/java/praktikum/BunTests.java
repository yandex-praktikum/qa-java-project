package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTests {

    @ParameterizedTest
    @ValueSource(strings = {
            "black bun",
            "white bun",
            ""
    })
    public void getNameReturnsNameFromConstructor(String name) {
        Bun bun = new Bun(name, 100);

        assertEquals(name, bun.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "100",
            "200.5",
            "0"
    })
    public void getPriceReturnsPriceFromConstructor(float price) {
        Bun bun = new Bun("black bun", price);

        assertEquals(price, bun.getPrice(), 0.001f);
    }
}
