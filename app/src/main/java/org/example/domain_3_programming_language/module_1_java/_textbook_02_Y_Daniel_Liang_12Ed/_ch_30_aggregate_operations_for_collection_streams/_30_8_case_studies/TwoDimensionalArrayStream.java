package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.util.IntSummaryStatistics;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// 30.8.3
public class TwoDimensionalArrayStream {
    private static int i = 0;

    public static void main(String[] args) {
        int[][] m = {{1, 2}, {3, 4}, {4, 5}, {1, 3}};

        int[] list = Stream.of(m)
                .map(e -> IntStream.of(e))
                .reduce((e1, e2) -> IntStream.concat(e1, e2))
                .get()
                .toArray();

        IntSummaryStatistics stats = IntStream.of(list).summaryStatistics();
        System.out.println("Max: " + stats.getMax());
        System.out.println("Min: " + stats.getMin());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());

        System.out.println("Sum of row ");
        Stream.of(m)
                .mapToInt(e -> IntStream.of(e).sum())
                .forEach(e -> System.out.println("Sum of row " + i++ + ": " + e));
    }
}

