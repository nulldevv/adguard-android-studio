package f8;

/** Flags.java */
public abstract class b$d {
    public final int a;
    public final int b;

    public b$d(int value, int value2) {
        this.a = value;
        this.b = value2;
    }

    public b$d(int value, int value2, f8.b$a item) {
        this(value, value2);
    }

    public static f8.b$d a(f8.b$d item, k8.j$a[] array) {
        int value = item.a;
        int value2 = item.b;
        int value3 = (value + value2);
        f8.b$c item2 = new f8.b$c(value3, array);
        return item2;
    }

    public static f8.b$b b(f8.b$d item) {
        int value = item.a;
        int value2 = item.b;
        int value3 = (value + value2);
        return new f8.b$b(value3);
    }

    public static f8.b$b c() {
        return new f8.b$b(0);
    }

    public abstract Object d(int value);

    public abstract int e(Object object);
}
