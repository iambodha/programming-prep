package eidip.market;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Round 2 · Part 2 · Order (15 P.)")
class OrderTest {
    @Test
    @DisplayName("2a totalCents (1 P.)")
    void totalCents() {
        assertEquals(900, new Order("Pingu", Fish.SALMON, 2).totalCents());
        assertEquals(120, new Order("Pingu", Fish.HERRING, 1).totalCents());
    }

    @Test
    @DisplayName("2b parse accepts valid lines (4 P.)")
    void parseValid() {
        Order plain = Order.parse("Pingu;SALMON;2");
        assertNotNull(plain);
        assertEquals("Pingu", plain.customer());
        assertEquals(Fish.SALMON, plain.fish());
        assertEquals(2, plain.pieces());

        Order messy = Order.parse("  Pingu Jr ; salmon ;  12 ");
        assertNotNull(messy, "Fields are trimmed and the fish name ignores case.");
        assertEquals("Pingu Jr", messy.customer());
        assertEquals(Fish.SALMON, messy.fish());
        assertEquals(12, messy.pieces());

        Order max = Order.parse("Rocky;Herring;99");
        assertNotNull(max);
        assertEquals(99, max.pieces());
    }

    @ParameterizedTest(name = "parse(\"{0}\") is null")
    @NullAndEmptySource
    @ValueSource(strings = {
        "Pingu;SALMON",
        "Pingu;SALMON;2;",
        "Pingu;SALMON;2;extra",
        ";SALMON;2",
        "   ;SALMON;2",
        "Pingu;;2",
        "Pingu;SHARK;2",
        "Pingu;SALMON;",
        "Pingu;SALMON;two",
        "Pingu;SALMON;2x",
        "Pingu;SALMON;0",
        "Pingu;SALMON;-1",
        "Pingu;SALMON;100",
        "Pingu;SALMON;99999999999",
    })
    @DisplayName("2b parse rejects invalid lines without throwing (5 P.)")
    void parseInvalid(String line) {
        assertNull(Order.parse(line));
    }

    @Test
    @DisplayName("2c equals compares values, not references (3 P.)")
    void equalsByValue() {
        Order a = new Order("Pingu", Fish.COD, 3);
        Order b = new Order(new String("Pingu"), Fish.COD, 3);
        assertEquals(a, b);
        assertEquals(b, a);
        assertNotEquals(a, new Order("Pingu", Fish.COD, 4));
        assertNotEquals(a, new Order("Pingu", Fish.TUNA, 3));
        assertNotEquals(a, new Order("Rocky", Fish.COD, 3));
        assertNotEquals(null, a);
        assertTrue(!a.equals(null), "equals(null) must return false.");
        assertTrue(!a.equals("Pingu;COD;3"), "An Order is never equal to a String.");
    }

    @Test
    @DisplayName("2c hashCode is consistent with equals (2 P.)")
    void hashCodeContract() {
        Order a = new Order("Pingu", Fish.COD, 3);
        Order b = new Order(new String("Pingu"), Fish.COD, 3);
        assertEquals(a.hashCode(), b.hashCode());
        Set<Order> set = new HashSet<>();
        set.add(a);
        set.add(b);
        assertEquals(1, set.size());
    }
}
