package com.example.vehicleservice.service;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public interface DataPool<T> {
    void put(T item);
    List<T> all();

    List<T> filter(Predicate<T> predicate);
    List<T> sorted(Comparator<T> comparator);
    void clear();
}
