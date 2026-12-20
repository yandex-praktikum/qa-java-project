package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class BunTest {

    Bun bun;

    @BeforeEach
    public void setUp() {
        bun = new Bun("Bun1", 10.0F);
    }

    @Test
    void getBunNameReturnsName() {

        assertEquals("Bun1", bun.getName());
    }

    @Test
    void getBunPriceReturnsPrice() {

        assertEquals(10.0F, bun.getPrice());
    }

}
