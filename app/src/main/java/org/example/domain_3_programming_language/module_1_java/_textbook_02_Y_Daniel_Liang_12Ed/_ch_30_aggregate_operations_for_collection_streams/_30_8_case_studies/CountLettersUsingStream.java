package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.util.Random;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// 30.8.2
public class CountLettersUsingStream {
    private static int count = 0;

    public static void main(String[] args) {
        Random random = new Random();
        Object[] chars = random.ints(100, (int) 'a', (int) 'z' + 1)
                .mapToObj(e -> (char) e).toArray();

        System.out.println("The lowercase letters are:");
        Stream.of(chars)
                .forEach(e -> System.out.print(e + (++count % 20 == 0 ? "\n" : " ")));

        count = 0; // Reset the count for columns
        System.out.println("\nThe occurrences of each letter are:");
        Stream.of(chars)
                .collect(Collectors.groupingBy(e -> e, TreeMap::new, Collectors.counting()))
                .forEach((k, v) -> System.out.print(v + " " + k + (++count % 10 == 0 ? "\n" : " ")));
    }
}
