package com.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EMA implements Averager {
    @Override
    public Map<Double, Double> process(Map<Double, Double> dataMap, int window) {
        List<Double> values = new ArrayList<>(dataMap.values());
        Map<Double, Double> result = new LinkedHashMap<>();

        if (values.size() < window) {
            return result;
        }

        double sum = 0;
        for (int i = 0; i < window; i++) {
            sum += values.get(i);
        }

        double alpha = 2.0 / (window + 1);
        double ema = sum / window;
        result.put((window + 1) / 2.0, ema);

        for (int i = window; i < values.size(); i++) {
            ema = alpha * values.get(i) + (1 - alpha) * ema;
            result.put((double) (i + 1), ema);
        }

        return result;
    }
}
