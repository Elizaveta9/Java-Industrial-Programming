package com.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Data {
    private static final String DATA_FILE = "data.txt";

    private final Map<Double, Double> dataMap = new LinkedHashMap<>();

    public Data() {
        load();
    }

    private void load() {
        try {
            String content = Files.readString(Path.of(DATA_FILE));
            String[] values = content.trim().split("\\s+");

            for (int i = 0; i < values.length; i++) {
                dataMap.put((double) (i + 1), Double.parseDouble(values[i]));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать файл " + DATA_FILE, e);
        }
    }

    public Map<Double, Double> getDataMap() {
        return dataMap;
    }
}
