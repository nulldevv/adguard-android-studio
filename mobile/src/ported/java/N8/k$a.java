package N8;

/** Regex.kt */
public final class k$a {
    public k$a() {}

    public k$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final int a(N8.k$a item, int value) {
        return item.b(value);
    }

    public final int b(int value) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return value;
        }
        return (value | 64);
    }
}
