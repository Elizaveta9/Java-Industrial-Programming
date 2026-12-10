package com.example;

import java.util.Map;
import java.util.Scanner;

import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;

public class App {
    public static void main(String[] args) {
        Data data = new Data();
        Map<Double, Double> dataMap = data.getDataMap();

        int window;
        try (Scanner scanner = new Scanner(System.in)) {
            window = readWindow(scanner, dataMap.size());
        }

        showChart("SMA", dataMap, new SMA().process(dataMap, window));
        showChart("EMA", dataMap, new EMA().process(dataMap, window));
        showChart("Медианный фильтр", dataMap, new MedianFilter().process(dataMap, window));
    }

    private static int readWindow(Scanner scanner, int dataSize) {
        while (true) {
            System.out.print("Введите размер окна (от 1 до " + dataSize + "): ");
            String input = scanner.nextLine().trim();

            try {
                int window = Integer.parseInt(input);
                if (window >= 1 && window <= dataSize) {
                    return window;
                }
            } catch (NumberFormatException ignored) {
                // Повторяем запрос при некорректном вводе.
            }

            System.out.println("Некорректный размер окна. Попробуйте снова.");
        }
    }

    private static void showChart(String title, Map<Double, Double> dataMap, Map<Double, Double> processedMap) {
        XYChart chart = new XYChartBuilder()
                .width(800)
                .height(600)
                .title(title)
                .xAxisTitle("X")
                .yAxisTitle("Y")
                .build();

        chart.addSeries("Исходные данные", toArray(dataMap, true), toArray(dataMap, false));
        chart.addSeries("Обработанные данные", toArray(processedMap, true), toArray(processedMap, false));

        new SwingWrapper<>(chart).displayChart();
    }

    private static double[] toArray(Map<Double, Double> map, boolean keys) {
        double[] result = new double[map.size()];
        int i = 0;

        for (Map.Entry<Double, Double> entry : map.entrySet()) {
            result[i++] = keys ? entry.getKey() : entry.getValue();
        }

        return result;
    }
}
