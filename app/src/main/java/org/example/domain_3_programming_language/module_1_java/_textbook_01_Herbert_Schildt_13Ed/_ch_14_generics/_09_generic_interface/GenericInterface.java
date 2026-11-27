package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._09_generic_interface;

// A generic interface example.

// A Min/Max interface.
interface MinMax<T extends Comparable<T>> {
    T min();

    T max();
}

// Now, implement MinMax
class MyClass<T extends Comparable<T>> implements MinMax<T> {
    T[] vals;

    public MyClass(T[] vals) {
        this.vals = vals;
    }

    // Return the minimum value in vals.
    public T min() {
        T v = vals[0];

        for (int i = 1; i < vals.length; i++)
            if (vals[i].compareTo(v) < 0) v = vals[i];

        return v;
    }

    // Return the maximum value in vals.
    public T max() {
        T v = vals[0];

        for (int i = 1; i < vals.length; i++)
            if (vals[i].compareTo(v) > 0) v = vals[i];

        return v;
    }
}

class GenericInterface {
    public static void main(String[] args) {
        Integer[] nums = {3, 4, 5, 6, 2, 1};
        Character[] chs = {'s', 'd', 'r', 'v', 'a', 'q'};

        MyClass<Integer> iob = new MyClass<Integer>(nums);
        MyClass<Character> cob = new MyClass<Character>(chs);

        System.out.println("iob - max: " + iob.max());
        System.out.println("iob - min: " + iob.min());

        System.out.println("cob - max: " + cob.max());
        System.out.println("cob - min: " + cob.min());
    }
}