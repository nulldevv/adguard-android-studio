package n7;

/** Flags.java */
public abstract class b$d {
    public final int a;
    public final int b;

    public b$d(int value, int value2) {
        this.a = value;
        this.b = value2;
    }

    public b$d(int value, int value2, n7.b$a item) {
        this(value, value2);
    }

    public static n7.b$d a(n7.b$d item, s7.j$a[] array) {
        int value = item.a;
        int value2 = item.b;
        int value3 = (value + value2);
        n7.b$c item2 = new n7.b$c(value3, array);
        return item2;
    }

    public static n7.b$b b(n7.b$d item) {
        int value = item.a;
        int value2 = item.b;
        int value3 = (value + value2);
        return new n7.b$b(value3);
    }

    public static n7.b$b c() {
        return new n7.b$b(0);
    }

    public abstract Object d(int value);

    public abstract int e(Object object);
}
