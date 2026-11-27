package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._07_creating_a_generic_method;

// Demonstrate a simple generic method.
class GenMethDemo {

    // Determine if an object is in an array.
    static <T extends Comparable<T>, V extends T> boolean isIn(T x, V[] y) {

        for (int i = 0; i < y.length; i++) {
            if (x.equals(y[i])) return true;
        }

        return false;
    }

    public static void main(String[] args) {
        // isIn on integers
        Integer[] nums = {1, 2, 3, 4, 5};

        if (isIn(2, nums))
            System.out.println("2 is in nums");

        if (!isIn(6, nums))
            System.out.println("6 is not in nums");

        System.out.println();

        // isIn on strings
        String[] strs = {"one", "two", "three", "four", "five"};

        if (isIn("one", strs))
            System.out.println("one is in strs");

        if (!isIn("six", strs))
            System.out.println("six is not in strs");
    }
}