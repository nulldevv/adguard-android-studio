package o6;

/** MapBuilder.kt */
public final class d$a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final int a(o6.d$a item, int value) {
        return item.c(value);
    }

    public static final int b(o6.d$a item, int value) {
        return item.d(value);
    }

    public final int c(int value) {
        int value2 = H6.l.c(value, 1);
        int value3 = (value2 * 3);
        return Integer.highestOneBit(value3);
    }

    public final int d(int value) {
        int value2 = Integer.numberOfLeadingZeros(value);
        return (value2 + 1);
    }

    public final o6.d e() {
        return o6.d.b();
    }
}
