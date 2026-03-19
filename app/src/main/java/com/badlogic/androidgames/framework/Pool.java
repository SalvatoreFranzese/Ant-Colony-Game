package com.badlogic.androidgames.framework;

import java.util.ArrayList;
import java.util.List;

public class Pool<T> {
    private final List<T> freeObjects;
    private final PoolObjectFactory<T> factory;
    private final int maxSize;

    public Pool(PoolObjectFactory<T> factory, int maxSize) {
        if (maxSize <= 0)
            throw new IllegalArgumentException("Max size must be > 0!");

        this.factory = factory;
        this.maxSize = maxSize;
        this.freeObjects = new ArrayList<>(maxSize);
    }

    /**
     * Creates or retrieves an object from the pool.
     */
    public T acquire() {
        return freeObjects.isEmpty() ? factory.createObject() : freeObjects.remove(freeObjects.size() - 1);
    }

    /**
     * Returns an object back to the pool.
     */
    public void release(T object) {
        if (freeObjects.size() < maxSize)
            freeObjects.add(object);
    }

    public interface PoolObjectFactory<T> {
        T createObject();
    }
}