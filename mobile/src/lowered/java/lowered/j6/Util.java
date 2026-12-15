package lowered.j6;

/** Util.java (j6.t) */
public final class Util {
    /** Ljava/nio/charset/Charset; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.j6.Util.a = o0;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.j6.Util.b();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.j6.BuildDispatchedCode.a();
                    return o0;
            }
        }
    }

    /** b()Z */
    public static int b() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "java.vendor";
        o0 = api.java.lang.System.getProperty(o0);
        o1 = "The Android Project";
        i0 = api.java.util.Objects.$equals(o0, o1);
        return i0;
    }

    /** c()I */
    public static int c() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.security.SecureRandom.$allocate();
                    ((api.java.security.SecureRandom) o0).$init();
                    i1 = 4;
                    o1 = new byte[i1];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.security.SecureRandom) o0).nextBytes(o1);
                    i3 = ((byte[]) o1)[i2];
                    i3 = i3 & 127;
                    i3 = i3 << 24;
                    i4 = 1;
                    i4 = ((byte[]) o1)[i4];
                    i4 = i4 & 255;
                    i4 = i4 << 16;
                    i3 = i3 | i4;
                    i4 = 2;
                    i4 = ((byte[]) o1)[i4];
                    i4 = i4 & 255;
                    i4 = i4 << 8;
                    i3 = i3 | i4;
                    i4 = 3;
                    i4 = ((byte[]) o1)[i4];
                    i4 = i4 & 255;
                    i3 = i3 | i4;
                    block = 1; continue;
                case 3:
                    return i3;
            }
        }
    }

    /** d(C)B */
    public static int d(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 33;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 126;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = (byte) arg1;
                    return arg1;
                case 3:
                    o0 = api.j6.TinkBugException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Not a printable ASCII character: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$3(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.j6.TinkBugException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Ljava/lang/String;)Lr6/a; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o0 = new byte[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i2 = api.j6.Util.d(i2);
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.r6.Bytes.a(o0);
                    return arg1;
            }
        }
    }
}
