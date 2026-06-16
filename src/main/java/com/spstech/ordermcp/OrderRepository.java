package com.spstech.ordermcp;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** In-memory order store. Swap for a real JPA repository in production. */
@Repository
public class OrderRepository {

    private final Map<String, Order> store = new ConcurrentHashMap<>();

    public OrderRepository() {
        store.put("1042", new Order("1042", "Aarav Sharma", "Mechanical Keyboard", "SHIPPED"));
        store.put("1043", new Order("1043", "Priya Nair", "27-inch Monitor", "PROCESSING"));
        store.put("1044", new Order("1044", "Aarav Sharma", "USB-C Hub", "DELIVERED"));
    }

    public String findStatus(String orderId) {
        Order o = store.get(orderId);
        return (o == null) ? "Order " + orderId + " not found"
                           : "Order " + orderId + " (" + o.item() + ") is " + o.status();
    }

    public List<Order> findByCustomer(String customer) {
        List<Order> result = new ArrayList<>();
        for (Order o : store.values()) {
            if (o.customer().equalsIgnoreCase(customer)) result.add(o);
        }
        return result;
    }

    public String cancel(String orderId) {
        Order o = store.get(orderId);
        if (o == null) return "Order " + orderId + " not found";
        store.put(orderId, new Order(o.id(), o.customer(), o.item(), "CANCELLED"));
        return "Order " + orderId + " has been cancelled";
    }
}
