package eidip.market;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 2 · Part 4 · Market (15 P.)")
class MarketTest {
    private static Market sample() {
        Market m = new Market();
        m.add(new Order("Rocky", Fish.TUNA, 2));    //  760
        m.add(new Order("Alba", Fish.SALMON, 1));   //  450
        m.add(new Order("Pingu", Fish.HERRING, 5)); //  600
        m.add(new Order("Alba", Fish.HERRING, 1));  //  120 -> Alba 570
        m.add(new Order("Bodo", Fish.COD, 3));      //  750
        m.add(new Order("Pingu", Fish.HERRING, 1)); //  120 -> Pingu 720
        m.add(new Order("Zed", Fish.COD, 3));       //  750
        return m;
    }

    private static Set<String> asText(List<Order> orders) {
        Set<String> result = new HashSet<>();
        for (Order o : orders) {
            result.add(o.toString());
        }
        return result;
    }

    @Test
    @DisplayName("add rejects null and duplicates (3 P.)")
    void add() {
        Market m = new Market();
        assertEquals(0, m.size());
        assertFalse(m.add(null));
        assertTrue(m.add(new Order("Pingu", Fish.COD, 3)));
        assertFalse(m.add(new Order(new String("Pingu"), Fish.COD, 3)), "An equal order is a duplicate.");
        assertTrue(m.add(new Order("Pingu", Fish.COD, 4)));
        assertEquals(2, m.size());
    }

    @Test
    @DisplayName("revenueByCustomer sums cents with alphabetical keys (4 P.)")
    void revenue() {
        Map<String, Integer> revenue = sample().revenueByCustomer();
        assertEquals(List.of("Alba", "Bodo", "Pingu", "Rocky", "Zed"), new ArrayList<>(revenue.keySet()),
                "Iterating over the keys must give alphabetical order.");
        assertEquals(Map.of("Alba", 570, "Bodo", 750, "Pingu", 720, "Rocky", 760, "Zed", 750), revenue);
        assertTrue(new Market().revenueByCustomer().isEmpty());
    }

    @Test
    @DisplayName("revenueByCustomer returns a fresh map (1 P.)")
    void revenueIsCopy() {
        Market m = sample();
        m.revenueByCustomer().clear();
        assertEquals(5, m.revenueByCustomer().size());
    }

    @Test
    @DisplayName("ranking: highest revenue first, ties by name (5 P.)")
    void ranking() {
        assertEquals(List.of("Rocky", "Bodo", "Zed", "Pingu", "Alba"), sample().ranking());
        assertEquals(List.of(), new Market().ranking());
    }

    @Test
    @DisplayName("select filters with a Predicate (2 P.)")
    void select() {
        Market m = sample();
        assertEquals(Set.of("Pingu;HERRING;5", "Alba;HERRING;1", "Pingu;HERRING;1"),
                asText(m.select(o -> o.fish() == Fish.HERRING)));
        assertEquals(Set.of("Pingu;HERRING;5", "Bodo;COD;3", "Zed;COD;3"),
                asText(m.select(o -> o.pieces() >= 3)));
        assertTrue(m.select(o -> false).isEmpty());
        m.select(o -> true).clear();
        assertEquals(7, m.size(), "Changing the returned list must not change the market.");
    }
}
