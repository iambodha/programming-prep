package eidip.market;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;

/** Part 4 · The fish market's order book. Choose suitable collections from java.util. */
public final class Market {
    private final Set<Order> orders = new HashSet<>();

    public boolean add(Order order) {
        return order != null && orders.add(order);
    }

    public int size() {
        return orders.size();
    }

    public Map<String, Integer> revenueByCustomer() {
        return new TreeMap<>(Stats.sumBy(orders, o -> o.customer(), o -> o.totalCents()));
    }

    public List<String> ranking() {
        Map<String, Integer> revenue = revenueByCustomer();
        List<String> names = new ArrayList<>(revenue.keySet());
        names.sort((a, b) -> {
            int byRevenue = Integer.compare(revenue.get(b), revenue.get(a));
            return byRevenue != 0 ? byRevenue : a.compareTo(b);
        });
        return names;
    }

    public List<Order> select(Predicate<? super Order> condition) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (condition.test(o)) {
                result.add(o);
            }
        }
        return result;
    }
}
