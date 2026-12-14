package z7;

/** Progressions.kt */
public class a implements Iterable, u7.a {
    public static final z7.a$a k;
    public final char e;
    public final char i;
    public final int j;

    static {
        z7.a$a item = new z7.a$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public a(char value, char value2, int value3) {
        if (value3 == 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Step must be non-zero.");
            throw illegalArgumentException;
        }
        if (value3 == -2147483648) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw illegalArgumentException2;
        }
        this.e = value;
        int value4 = n7.c.c((int) value, (int) value2, value3);
        char value5 = (char) value4;
        this.i = value5;
        this.j = value3;
    }

    public final char b() {
        return this.e;
    }

    public final char c() {
        return this.i;
    }

    public f7.p d() {
        char value = this.e;
        char value2 = this.i;
        int value3 = this.j;
        z7.b item = new z7.b(value, value2, value3);
        return item;
    }

    public java.util.Iterator iterator() {
        f7.p item = this.d();
        return item;
    }
}
