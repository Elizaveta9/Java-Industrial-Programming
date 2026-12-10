package com.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SMA implements Averager {
    @Override
    public Map<Double, Double> process(Map<Double, Double> dataMap, int window) {
        List<Double> values = new ArrayList<>(dataMap.values());
        Map<Double, Double> result = new LinkedHashMap<>();

        for (int i = 0; i + window <= values.size(); i++) {
            double sum = 0;
            for (int j = i; j < i + window; j++) {
                sum += values.get(j);
            }

            double x = i + (window + 1) / 2.0;
            result.put(x, sum / window);
        }

        return result;
    }
}
