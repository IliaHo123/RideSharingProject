package com.hit.dao;

import com.hit.dm.Ride;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementation of IDao that saves data to a file.
 */
public class DaoFileImpl implements IDao<Ride> {

    private String filePath;
    private Map<String, Ride> dataMap;

    public DaoFileImpl(String filePath) {
        this.filePath = filePath;
        this.dataMap = new HashMap<>();
        loadFromFile();
    }

    @Override
    public void save(Ride item) throws IOException {
        dataMap.put(item.getId(), item);
        saveToFile();
    }

    @Override
    public void delete(Ride item) throws IOException {
        dataMap.remove(item.getId());
        saveToFile();
    }

    @Override
    public Ride get(String id) throws IOException {
        return dataMap.get(id);
    }

    @Override
    public List<Ride> getAll() throws IOException {
        return new ArrayList<>(dataMap.values());
    }

    private void saveToFile() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(dataMap);
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(filePath);
        if (file.exists() && file.length() > 0) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                dataMap = (Map<String, Ride>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                dataMap = new HashMap<>();
            }
        }
    }
}