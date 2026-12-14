package lowered.r5;

/** r5.g */
public final class g {
    /** Ljava/nio/charset/Charset; */
    public static Object a;
    /** Ljava/nio/charset/Charset; */
    public static Object b;
    /** Ljava/nio/charset/Charset; */
    public static Object c;
    /** Ljava/nio/charset/Charset; */
    public static Object d;
    public static boolean e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.nio.charset.Charset.defaultCharset();
                    api.r5.g.a = o0;
                    o0 = "SJIS";
                    o0 = api.java.nio.charset.Charset.forName(o0);
                    api.r5.g.b = o0;
                case 1:
                    try {
                        o0 = "GB2312";
                        o0 = api.java.nio.charset.Charset.forName(o0);
                    } catch (caught.api.java.nio.charset.UnsupportedCharsetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    api.r5.g.c = o0;
                    o0 = "EUC_JP";
                    o0 = api.java.nio.charset.Charset.forName(o0);
                    api.r5.g.d = o0;
                    o1 = api.r5.g.b;
                    o2 = api.r5.g.a;
                    i1 = ((api.java.nio.charset.Charset) o1).$equals(o2);
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.nio.charset.Charset) o0).$equals(o2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    i0 = 1;
                case 9:
                    api.r5.g.e = i0;
                    return;
            }
        }
    }
}
