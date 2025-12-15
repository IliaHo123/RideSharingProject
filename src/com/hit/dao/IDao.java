package com.hit.dao;

import java.io.IOException;

/**
 * Interface for Data Access Object.
 * Provides CRUD operations for data storage.
 *
 * @param <T> The type of object to store
 */
public interface IDao<T> {

    /**
     * Saves an item to storage.
     */
    void save(T item) throws IOException;

    /**
     * Deletes an item from storage.
     */
    void delete(T item) throws IOException;

    /**
     * Gets an item by its ID.
     */
    T get(String id) throws IOException;

    /**
     * Gets all items from storage.
     */
    java.util.List<T> getAll() throws IOException;
}