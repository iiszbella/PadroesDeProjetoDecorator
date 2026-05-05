import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BebidaDecoratorTest {

    @Test
    void testCafeSimples() {
        Bebida cafe = new Cafe();
        assertEquals(5.0f, cafe.getCusto());
        assertEquals("Café", cafe.getDescricao());
    }

    @Test
    void testCafeComLeite() {
        Bebida cafeComLeite = new Leite(new Cafe());
        assertEquals(6.5f, cafeComLeite.getCusto());
        assertEquals("Café + Leite", cafeComLeite.getDescricao());
    }

    @Test
    void testCafeComChocolate() {
        Bebida cafeComChocolate = new Chocolate(new Cafe());
        assertEquals(7.0f, cafeComChocolate.getCusto());
        assertEquals("Café + Chocolate", cafeComChocolate.getDescricao());
    }

    @Test
    void testCafeComChantilly() {
        Bebida cafeComChantilly = new Chantilly(new Cafe());
        assertEquals(6.0f, cafeComChantilly.getCusto());
        assertEquals("Café + Chantilly", cafeComChantilly.getDescricao());
    }

    @Test
    void testCafeCompleto() {
        Bebida cafeCompleto = new Chantilly(new Chocolate(new Leite(new Cafe())));
        assertEquals(9.5f, cafeCompleto.getCusto());
        assertEquals("Café + Leite + Chocolate + Chantilly", cafeCompleto.getDescricao());
    }
}

