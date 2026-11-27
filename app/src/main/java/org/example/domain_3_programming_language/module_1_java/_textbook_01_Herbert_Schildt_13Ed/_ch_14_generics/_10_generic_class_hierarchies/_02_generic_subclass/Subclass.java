package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._10_generic_class_hierarchies._02_generic_subclass;

class NonGen {
    int num;

    public NonGen(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }
}

class Gen<T> extends NonGen {
    T ob;

    public Gen(int num, T ob) {
        super(num);
        this.ob = ob;
    }

    public T getOb() {
        return ob;
    }
}

class Subclass {
    public static void main(String[] args) {
        Gen<String> w = new Gen<String>(22, "hello");

        System.out.println(w.getNum());
        System.out.println(w.getOb());
    }
}