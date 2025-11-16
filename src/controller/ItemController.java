package controller;

import model.Item;
import java.util.ArrayList;
import java.util.List;

public class ItemController {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void updateItem(int index, Item item) {
        items.set(index, item);
    }

    public void deleteItem(int index) {
        items.remove(index);
    }

    public List<Item> getAll() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}
