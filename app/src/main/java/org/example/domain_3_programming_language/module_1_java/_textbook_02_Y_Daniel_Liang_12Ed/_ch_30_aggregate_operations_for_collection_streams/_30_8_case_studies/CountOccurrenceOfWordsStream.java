package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// 30.8.6
public class CountOccurrenceOfWordsStream {
    public static void main(String[] args) {
        // Set text in a string
        String text = "Good morning. Have a good class. "
                + "Have a good visit. Have fun!";

        Stream.of(text.split("[\\s+\\p{Punct}]"))
                .parallel()
                .filter(e -> !e.isEmpty())
                .collect(Collectors.groupingBy(String::toLowerCase, TreeMap::new, Collectors.counting()))
                .forEach((k, v) -> System.out.println(k + " " + v));
    }
}