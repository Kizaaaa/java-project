package library.repository;

import library.model.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ItemRepository implements Repository<Item> {
    private final List<Item> items = new ArrayList<>();

    @Override
    public void save(Item item) {
        Item existing = findById(item.getId());
        if (existing != null) {
            items.remove(existing);
        }
        items.add(item);
    }

    @Override
    public Item findById(String id) {
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public List<Item> findAll() {
        List<Item> copy = new ArrayList<>(items);
        Collections.sort(copy);
        return copy;
    }
}
