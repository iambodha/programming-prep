package eidip.market;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/** Part 3 · Generic helpers that work for any element type. */
public final class Stats {
    private Stats() {
    }

    /**
     * Groups the items by {@code key} and adds up {@code amount} per group.
     * Returns a new map from each key that occurs to the sum of its amounts.
     */
    public static <T, K> Map<K, Integer> sumBy(Iterable<T> items,
                                              Function<? super T, ? extends K> key,
                                              Function<? super T, Integer> amount) {
        Map<K, Integer> result = new HashMap<>();
        for (T item : items) {
            K k = key.apply(item);
            result.put(k, result.getOrDefault(k, 0) + amount.apply(item));
        }
        return result;
    }
}
