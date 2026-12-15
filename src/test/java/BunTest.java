import org.junit.Test;
import praktikum.Bun;

import static org.junit.Assert.assertEquals;

public class BunTest {
    private final Bun bun = new Bun("black bun", 100);

    @Test
    public void returnsName() {
        assertEquals("black bun", bun.getName());
    }

    @Test
    public void returnsPrice() {
        assertEquals(100f, bun.getPrice(), 0f);
    }
}
