package ua.khpi.oop.lab08.service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import ua.khpi.oop.lab08.model.TravelItem;

public class TravelPlan implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<TravelItem> items = new ArrayList<>();

    public void addItem(TravelItem item) {
        items.add(item);
    }

    public List<TravelItem> getItems() {
        return List.copyOf(items);
    }

    public int size() {
        return items.size();
    }
}