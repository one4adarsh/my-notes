package org.example.domain_3_programming_language.module_1_java._textbook_02_Y_Daniel_Liang_12Ed._ch_30_aggregate_operations_for_collection_streams._30_8_case_studies;

import java.io.File;
import java.nio.file.Files;
import java.util.Scanner;

// 30.8.4
public class DirectorySizeStream {
    public static void main(String[] args) throws Exception {
        // Prompt the user to enter a directory or a file
        System.out.print("Enter a directory or a file: ");
        Scanner input = new Scanner(System.in);
        String directory = input.nextLine();

        // Display the size
        System.out.println(getSize(new File(directory)) + " bytes");
    }

    public static long getSize(File file) {
        if (file.isFile()) {
            return file.length();
        } else {
            try {
                return Files.list(file.toPath())
                        .parallel()
                        .mapToLong(e -> getSize(e.toFile()))
                        .sum();
            } catch (Exception ex) {
                return 0;
            }
        }
    }
}
