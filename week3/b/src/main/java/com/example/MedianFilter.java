package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MedianFilter implements Averager {
    @Override
    public Map<Double, Double> process(Map<Double, Double> dataMap, int window) {
        List<Double> values = new ArrayList<>(dataMap.values());
        Map<Double, Double> result = new LinkedHashMap<>();

        for (int i = 0; i + window <= values.size(); i++) {
            List<Double> sorted = new ArrayList<>(values.subList(i, i + window));
            Collections.sort(sorted);

            double median;
            if (window % 2 == 1) {
                median = sorted.get(window / 2);
            } else {
                median = (sorted.get(window / 2 - 1) + sorted.get(window / 2)) / 2.0;
            }

            double x = i + (window + 1) / 2.0;
            result.put(x, median);
        }

        return result;
    }
}
