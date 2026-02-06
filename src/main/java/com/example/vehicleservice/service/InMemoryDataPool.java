package com.example.vehicleservice.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class InMemoryDataPool<T> implements DataPool<T> {
    private final List<T> items = new ArrayList<>();

    @Override
    public void put(T item) { items.add(item); }

    @Override
    public List<T> all() { return new ArrayList<>(items); }

    @Override
    public List<T> filter(Predicate<T> predicate) {
        List<T> res = new ArrayList<>();
        for (T it : items) {
            if (predicate.test(it)) res.add(it);
        }
        return res;
    }

    @Override
    public List<T> sorted(Comparator<T> comparator) {
        List<T> res = all();
        res.sort(comparator);
        return res;
    }

    @Override
    public void clear() { items.clear(); }
}
