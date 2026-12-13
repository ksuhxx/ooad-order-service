package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by DHL. The tracking note starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "DHL: " + items.size() + " item(s) sent by express, arrives in 1-2 days";
    }
}
