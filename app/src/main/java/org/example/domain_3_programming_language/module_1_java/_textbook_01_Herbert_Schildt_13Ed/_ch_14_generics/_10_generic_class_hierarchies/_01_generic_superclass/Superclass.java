package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._10_generic_class_hierarchies._01_generic_superclass;

// in generic hierarchy, any type arguments needed by a generic superclass must be passed up the hierarchy by all subclasses

class Gen<T> {
    T ob;

    public Gen(T ob) {
        this.ob = ob;
    }

    public T getOb() {
        return ob;
    }
}


class Gen2<T, V> extends Gen<T> {
    V ob2;

    public Gen2(T ob, V ob2) {
        super(ob);
        this.ob2 = ob2;
    }

    public V getOb2() {
        return ob2;
    }
}

class Superclass {
    public static void main(String[] args) {
        Gen2<String, Integer> x = new Gen2<String, Integer>("Hello", 77);
        System.out.println(x.getOb());
        System.out.println(x.getOb2());
    }
}