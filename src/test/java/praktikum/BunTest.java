package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @Test
    @DisplayName("getName() should return bun name")
    public void testGetName() {
        Bun bun = new Bun("Burger", 150.0F);
        assertEquals("Burger", bun.getName());
    }

    @Test
    @DisplayName("getPrice() should return bun price")
    public void testGetPrice() {
        Bun bun = new Bun("Burger", 150.0F);
        assertEquals(150.0F, bun.getPrice());
    }
}