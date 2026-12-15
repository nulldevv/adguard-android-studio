package lowered.u9;

/** ReverseMap.java (u9.B0) */
public final class ReverseMap {
    /** Lu9/j0; */
    public static Object a;
    /** Lu9/j0; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "in-addr.arpa.";
        o0 = api.u9.Name.l(o0);
        api.u9.ReverseMap.a = o0;
        o0 = "ip6.arpa.";
        o0 = api.u9.Name.l(o0);
        api.u9.ReverseMap.b = o0;
        return;
    }

    /** a(Ljava/net/InetAddress;)Lu9/j0; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.java.net.InetAddress) arg1).getAddress();
        arg1 = api.u9.ReverseMap.b(arg1);
        return arg1;
    }

    /** b([B)Lu9/j0; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 4;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 16;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "array must contain 4 or 16 elements";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    o3 = ".";
                    i4 = 1;
                    if (i2 != i1) { block = 10; continue; }
                case 5:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 - i4;
                case 6:
                    if (i2 < 0) { block = 19; continue; }
                case 7:
                    i4 = ((byte[]) arg1)[i2];
                    i4 = i4 & 255;
                    ((api.java.lang.StringBuffer) o0).append$2(i4);
                    if (i2 <= 0) { block = 9; continue; }
                case 8:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 9:
                    i2 = i2 + -1;
                    block = 6; continue;
                case 10:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 - i4;
                case 11:
                    if (i2 < 0) { block = 19; continue; }
                case 12:
                    i5 = ((byte[]) arg1)[i2];
                    i6 = i5 & 255;
                    i6 = i6 >> i1;
                    i5 = i5 & 15;
                    o5 = new int[] {i6, i5};
                    i6 = i4;
                case 13:
                    if (i6 < 0) { block = 18; continue; }
                case 14:
                    i7 = ((int[]) o5)[i6];
                    o7 = api.java.lang.Integer.toHexString(i7);
                    ((api.java.lang.StringBuffer) o0).append(o7);
                    if (i2 > 0) { block = 16; continue; }
                case 15:
                    if (i6 <= 0) { block = 17; continue; }
                case 16:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 17:
                    i6 = i6 + -1;
                    block = 13; continue;
                case 18:
                    i2 = i2 + -1;
                    block = 11; continue;
                case 19:
                    try {
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                        if (iA0 != i1) { block = 21; continue; }
                    } catch (caught.u9.TextParseException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 20:
                    try {
                        arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                        o0 = api.u9.ReverseMap.a;
                        arg1 = api.u9.Name.n(arg1, o0);
                        return arg1;
                    } catch (caught.u9.TextParseException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 21:
                    try {
                        arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                        o0 = api.u9.ReverseMap.b;
                        arg1 = api.u9.Name.n(arg1, o0);
                    } catch (caught.u9.TextParseException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    return arg1;
                case 23:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "name cannot be invalid";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
