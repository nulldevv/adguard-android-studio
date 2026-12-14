package U8;

/** SystemProps.common.kt */
public final class I {
    private I() {}

    public static final int a(String text, int value, int value2, int value3) {
        long value4 = (long) value;
        long value5 = (long) value2;
        long value6 = (long) value3;
        long value7 = U8.G.c(text, value4, value5, value6);
        return (int) value7;
    }

    public static final long b(String text, long value, long value2, long value3) {
        String text2 = U8.G.d(text);
        if (text2 != null) {
            Long item = N8.o.o(text2);
            if (item == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("System property \'");
                stringBuilder.append(text);
                stringBuilder.append("\' has unrecognized value \'");
                stringBuilder.append(text2);
                stringBuilder.append((char) 39);
                String text3 = stringBuilder.toString();
                String text4 = text3.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text4);
                throw illegalStateException;
            }
            long value4 = item.longValue();
            int value5 = Long.compare(value2, value4);
            if (value5 > 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("System property \'");
                stringBuilder2.append(text);
                stringBuilder2.append("\' should be in range ");
                stringBuilder2.append(value2);
                stringBuilder2.append("..");
                stringBuilder2.append(value3);
                stringBuilder2.append(", but is \'");
                stringBuilder2.append(value4);
                stringBuilder2.append((char) 39);
                String text5 = stringBuilder2.toString();
                String text6 = text5.toString();
                IllegalStateException illegalStateException2 = new IllegalStateException(text6);
                throw illegalStateException2;
            }
            int value6 = Long.compare(value4, value3);
            if (value6 > 0) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("System property \'");
                stringBuilder3.append(text);
                stringBuilder3.append("\' should be in range ");
                stringBuilder3.append(value2);
                stringBuilder3.append("..");
                stringBuilder3.append(value3);
                stringBuilder3.append(", but is \'");
                stringBuilder3.append(value4);
                stringBuilder3.append((char) 39);
                String text7 = stringBuilder3.toString();
                String text8 = text7.toString();
                IllegalStateException illegalStateException3 = new IllegalStateException(text8);
                throw illegalStateException3;
            }
            return value4;
        }
        return value;
    }

    public static final String c(String text, String text2) {
        String text3 = U8.G.d(text);
        if (text3 != null) {
            return text3;
        }
        return text2;
    }

    public static final boolean d(String text, boolean flag) {
        String text2 = U8.G.d(text);
        if (text2 == null) {
            return flag;
        }
        return Boolean.parseBoolean(text2);
    }

    public static int e(String text, int value, int value2, int value3, int value4, Object object) {
        int value5 = (value4 & 4);
        if (value5 == 0) {
            int value6 = (value4 & 8);
            if (value6 == 0) {
                return U8.G.b(text, value, value2, value3);
            }
            return U8.G.b(text, value, value2, 0x7fffffff);
        }
        int value7 = (value4 & 8);
        if (value7 == 0) {
            return U8.G.b(text, value, 1, value3);
        }
        return U8.G.b(text, value, 1, 0x7fffffff);
    }

    public static long f(String text, long value, long value2, long value3, int value4, Object object) {
        int value5 = (value4 & 4);
        if (value5 == 0) {
            int value6 = (value4 & 8);
            if (value6 == 0) {
                return U8.G.c(text, value, value2, value3);
            }
            return U8.G.c(text, value, value2, 9223372036854775807L);
        }
        int value7 = (value4 & 8);
        if (value7 == 0) {
            return U8.G.c(text, value, 1L, value3);
        }
        return U8.G.c(text, value, 1L, 9223372036854775807L);
    }
}
