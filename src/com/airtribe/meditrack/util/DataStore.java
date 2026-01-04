package com.airtribe.meditrack.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Generic class for in-memory data storage.
 * 
 * @param <T> The type of the entity to store.
 */
public class DataStore<T> {
    private final Map<Long, T> dataMap;

    public DataStore() {
        this.dataMap = new HashMap<>();
    }

    public void add(Long id, T item) {
        dataMap.put(id, item);
    }

    public Optional<T> get(Long id) {
        return Optional.ofNullable(dataMap.get(id));
    }

    public List<T> getAll() {
        return new ArrayList<>(dataMap.values());
    }

    public void remove(Long id) {
        dataMap.remove(id);
    }

    public boolean exists(Long id) {
        return dataMap.containsKey(id);
    }
}
