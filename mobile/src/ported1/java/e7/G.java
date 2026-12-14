package e7;

/** UnsignedUtils.kt */
public final class G {
    private G() {}

    public static final int a(int value, int value2) {
        int value3 = (value ^ -2147483648);
        int value4 = (value2 ^ -2147483648);
        return kotlin.jvm.internal.p.i(value3, value4);
    }

    public static final int b(long value, long value2) {
        long value3 = (value ^ -9223372036854775808L);
        long value4 = (value2 ^ -9223372036854775808L);
        return kotlin.jvm.internal.p.j(value3, value4);
    }

    public static final String c(long value) {
        return e7.G.d(value, 10);
    }

    public static final String d(long value, int value2) {
        int value3 = Long.compare(value, 0L);
        if (value3 < 0) {
            long value4 = (value >>> 1);
            long value5 = (long) value2;
            long value6 = (value4 / value5);
            long value7 = (value6 << 1);
            long value8 = (value7 * value5);
            long value9 = (value - value8);
            int value10 = Long.compare(value9, value5);
            if (value10 < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                int value11 = N8.a.a(value2);
                String text = Long.toString(value7, value11);
                kotlin.jvm.internal.p.f((Object) text, "toString(...)");
                stringBuilder.append(text);
                int value12 = N8.a.a(value2);
                String text2 = Long.toString(value9, value12);
                kotlin.jvm.internal.p.f((Object) text2, "toString(...)");
                stringBuilder.append(text2);
                return stringBuilder.toString();
            }
            long value13 = (value9 - value5);
            long value14 = (value7 + 1L);
            StringBuilder stringBuilder2 = new StringBuilder();
            int value15 = N8.a.a(value2);
            String text3 = Long.toString(value14, value15);
            kotlin.jvm.internal.p.f((Object) text3, "toString(...)");
            stringBuilder2.append(text3);
            int value16 = N8.a.a(value2);
            String text4 = Long.toString(value13, value16);
            kotlin.jvm.internal.p.f((Object) text4, "toString(...)");
            stringBuilder2.append(text4);
            return stringBuilder2.toString();
        }
        int value17 = N8.a.a(value2);
        String text5 = Long.toString(value, value17);
        kotlin.jvm.internal.p.f((Object) text5, "toString(...)");
        return text5;
    }
}
