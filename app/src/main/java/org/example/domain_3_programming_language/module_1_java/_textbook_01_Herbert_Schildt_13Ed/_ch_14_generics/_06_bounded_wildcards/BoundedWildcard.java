package org.example.domain_3_programming_language.module_1_java._textbook_01_Herbert_Schildt_13Ed._ch_14_generics._06_bounded_wildcards;

// upper bound for a wild card - <? extends superclass>
// lowed bound for a wild card - <? super subclass>

// Bounded Wildcard arguments.

// Two-dimensional coordinates.
class TwoD {
    int x, y;

    TwoD(int a, int b) {
        x = a;
        y= b;
    }
}

// Three-dimensional coordinates.
class ThreeD extends TwoD {
    int z;

    public ThreeD(int a, int b, int c) {
        super(a, b);
        z = c;
    }
}

// Four-dimensional coordinates.
class FourD extends ThreeD{
    int t;

    public FourD(int a, int b, int c, int d) {
        super(a, b, c);
        t = d;
    }
}

// This class holds an array of coordinate objects.
class Coords<T extends TwoD> {
    T[] coords;

    public Coords(T[] coords) {
        this.coords = coords;
    }
}

// Demonstrate a bounded wildcard.
class BoundedWildcard {
    static void showXY(Coords<?> c){
        System.out.println("X Y coordinates: ");
        for(int i=0; i<c.coords.length; i++) {
            System.out.println(c.coords[i].x + " " + c.coords[i].y);
        }
        System.out.println();
    }

    static void showXYZ(Coords<? extends ThreeD> c) {
        System.out.println("X Y Z coordinates: ");
        for(int i=0; i<c.coords.length; i++) {
            System.out.println(c.coords[i].x + " " + c.coords[i].y + " " + c.coords[i].z);
        }
        System.out.println();
    }

    static void showAll(Coords<? extends FourD> c) {
        System.out.println("X Y Z T coordinates: ");
        for(int i=0; i<c.coords.length; i++) {
            System.out.println(c.coords[i].x + " " + c.coords[i].y + " " + c.coords[i].z + " " + c.coords[i].t);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        TwoD[] td = {
                new TwoD(0, 0),
                new TwoD(1, 2),
                new TwoD(3, 5),
                new TwoD(-19, 33)
        };

        Coords<TwoD> tdc = new Coords<TwoD>(td);

        System.out.println("Contents of tdc.");
        showXY(tdc); // OK, is a TwoD
//  showXYZ(tdc); // Error, not a ThreeD
//  showAll(tdc); // Error, not a FourD

        // Now, create some FourD objects.
        FourD[] fd = {
                new FourD(0, 0 ,0 ,0),
                new FourD(1, 2 ,3 ,4),
                new FourD(33, 22 , 11 ,-11)
        };
        Coords<FourD> fdc = new Coords<FourD>(fd);

        System.out.println("Contents of fdc.");

        // These are all OK.
        showXY(fdc);
        showXYZ(fdc);
        showAll(fdc);
    }
}