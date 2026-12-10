package com.example;

import java.util.Map;

public interface Averager {
    Map<Double, Double> process(Map<Double, Double> dataMap, int window);
}
