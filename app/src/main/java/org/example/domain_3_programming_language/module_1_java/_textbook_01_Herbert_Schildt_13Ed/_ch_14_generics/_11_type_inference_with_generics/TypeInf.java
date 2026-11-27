package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._11_type_inference_with_generics;
// old way -> MyClass<Integer, String> mcOb = new MyClass<Integer, String>(22, "Hello");
// new way -> MyClass<integer, String> mcOb = new MyClass<>(22, "Hello");

// instance creation uses <>, which is empty type arguments
// This is referred to as diamond operator
// It tells the compiler to infer the type arguments needed by the constructor in the new operation


// local variable type inference is also possible
// var mcOb = new MyClass<String, Integer>("Hello", 33);