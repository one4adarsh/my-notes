package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.util.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;

// 30.8.3
public class CountOccurrenceOfLettersInAString {
    private static int count = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = input.nextLine();

        count = 0; // Reset the count for columns
        System.out.println("The occurrences of each letter are:");
        Stream.of(toCharacterArray(s.toCharArray()))
                .filter(Character::isLetter)
                .map(Character::toUpperCase)
                .collect(Collectors.groupingBy(e -> e, TreeMap::new, Collectors.counting()))
                .forEach((k, v) -> System.out.print(v + " " + k + (++count % 10 == 0 ? "\n" : " ")));
    }

    public static Character[] toCharacterArray(char[] list) {
        Character[] result = new Character[list.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = list[i];
        }
        return result;
    }
}
