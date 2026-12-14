package x7;

/** Random.kt */
public final class d {
    private d() {}

    public static final String a(Object from, Object until) {
        kotlin.jvm.internal.p.g(from, "from");
        kotlin.jvm.internal.p.g(until, "until");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Random range is empty: [");
        stringBuilder.append(from);
        stringBuilder.append(", ");
        stringBuilder.append(until);
        stringBuilder.append(").");
        return stringBuilder.toString();
    }

    public static final void b(int value, int value2) {
        if (value2 <= value) {
            Integer integer = Integer.valueOf(value);
            Integer integer2 = Integer.valueOf(value2);
            String text = x7.d.a((Object) integer, (Object) integer2);
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static final void c(long value, long value2) {
        int value3 = Long.compare(value2, value);
        if (value3 <= 0) {
            Long item = Long.valueOf(value);
            Long item2 = Long.valueOf(value2);
            String text = x7.d.a((Object) item, (Object) item2);
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static final int d(int value) {
        int value2 = Integer.numberOfLeadingZeros(value);
        return (31 - value2);
    }

    public static final int e(int value, int value2) {
        int value3 = (32 - value2);
        int value4 = (value >>> value3);
        int value5 = -value2;
        int value6 = (value5 >> 31);
        return (value4 & value6);
    }
}
