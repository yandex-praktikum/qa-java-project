package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @Test
    public void shouldReturnBunName() {
        Bun bun = new Bun("Краторная булка N-200i", 100);

        String actual = bun.getName();
        String expected = "Краторная булка N-200i";

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnBunPrice() {
        Bun bun = new Bun("Флюоресцентная булка R2-D3", 200);

        float actual = bun.getPrice();
        float expected = 200;

        assertEquals(expected, actual);
    }
}
