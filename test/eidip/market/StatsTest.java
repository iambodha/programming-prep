package eidip.market;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 2 · Part 3 · Generic sumBy (7 P.)")
class StatsTest {
    @Test
    @DisplayName("sumBy counts words by length (3 P.)")
    void wordsByLength() {
        List<String> words = List.of("ice", "a", "sea", "b", "floe");
        Map<Integer, Integer> counts = Stats.sumBy(words, w -> w.length(), w -> 1);
        assertEquals(Map.of(1, 2, 3, 2, 4, 1), counts);
    }

    @Test
    @DisplayName("sumBy adds pieces per fish (3 P.)")
    void piecesPerFish() {
        List<Order> orders = List.of(
                new Order("Pingu", Fish.COD, 2),
                new Order("Rocky", Fish.SALMON, 1),
                new Order("Alba", Fish.COD, 5));
        Map<Fish, Integer> pieces = Stats.sumBy(orders, o -> o.fish(), o -> o.pieces());
        assertEquals(Map.of(Fish.COD, 7, Fish.SALMON, 1), pieces);
    }

    @Test
    @DisplayName("sumBy of nothing is an empty map (1 P.)")
    void empty() {
        assertTrue(Stats.sumBy(List.<String>of(), w -> w, w -> 1).isEmpty());
    }
}
