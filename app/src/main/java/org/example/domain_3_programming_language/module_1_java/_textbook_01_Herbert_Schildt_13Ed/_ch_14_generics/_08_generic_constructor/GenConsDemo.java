package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._08_generic_constructor;

// Use a generic constructor.
class GenCons {
    private double val;

    <T extends Number> GenCons(T t) {
        val = t.doubleValue();
    }

    void showVal() {
        System.out.println("val: " + val);
    }
}

class GenConsDemo {
    public static void main(String[] args) {
        GenCons t1 = new GenCons(22);
        GenCons t2 = new GenCons(32.23);

        t1.showVal();
        t2.showVal();
    }
}