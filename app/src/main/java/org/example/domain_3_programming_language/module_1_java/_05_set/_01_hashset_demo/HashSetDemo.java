package org.example.domain_3_programming_language.module_1_java._05_set._01_hashset_demo;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void printSet(Set<String> stringSet) {
        for (String s : stringSet)
            System.out.print(s + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        // Insert
        set.add("London");
        set.add("Paris");
        set.add("New York");
        set.add("San Francisco");
        set.add("New York");
        printSet(set);

        System.out.println(set.size() + " elements in set");
    }
}
