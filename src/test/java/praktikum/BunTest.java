package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BunTest {

    @ParameterizedTest
    @CsvSource({
            "black bun, 100",
            "white bun, 200",
            "red bun, 150.5"
    })
    void getNameReturnsCorrectName(String name, float price) {
        Bun bun = new Bun(name, price);

        assertEquals(name, bun.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "black bun, 100",
            "white bun, 200",
            "red bun, 150.5"
    })
    void getPriceReturnsCorrectPrice(String name, float price) {
        Bun bun = new Bun(name, price);

        assertEquals(price, bun.getPrice());
    }
}
