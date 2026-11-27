package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.util.Scanner;
import java.util.stream.*;

// 30.8.1
public class AnalyzeNumbersUsingStream {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of items: ");
        int n = input.nextInt();
        double[] numbers = new double[n];

        System.out.print("Enter the numbers: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = input.nextDouble();
        }

        double average = DoubleStream.of(numbers).average().getAsDouble();
        System.out.println("Average is " + average);
        System.out.println("Number of elements above the average is "
                + DoubleStream.of(numbers).filter(e -> e > average).count());
    }
}