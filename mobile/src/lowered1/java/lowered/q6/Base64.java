package lowered.q6;

/** Base64.java (q6.g) */
public final class Base64 {
    /** Ljava/nio/charset/Charset; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.q6.Base64.a = o0;
        return;
    }

    /** a(Ljava/lang/String;I)[B */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.q6.Base64.a;
        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
        arg1 = api.q6.Base64.b(arg1, arg2);
        return arg1;
    }

    /** b([BI)[B */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.q6.Base64.c(arg1, i1, i0, arg2);
        return arg1;
    }

    /** c([BIII)[B */
    public static Object c(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q6.Base64$b.$allocate();
                    i1 = arg3 * 3;
                    i1 = i1 / 4;
                    o1 = new byte[i1];
                    ((api.q6.Base64$b) o0).$init(arg4, o1);
                    arg4 = 1;
                    iA0 = ((api.q6.Base64$b) o0).a(arg1, arg2, arg3, arg4);
                    if (iA0 == 0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.q6.Base64$a) o0).b;
                    oA1 = ((api.q6.Base64$a) o0).a;
                    arg3 = java.lang.reflect.Array.getLength(oA1);
                    if (iA0 != arg3) { block = 3; continue; }
                case 2:
                    return oA1;
                case 3:
                    oA2 = new byte[iA0];
                    arg4 = 0;
                    oA3 = null;
                    api.java.lang.System.arraycopy(oA1, arg4, oA2, arg4, iA0);
                    return oA2;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "bad base-64";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d([B)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        arg1 = api.q6.Base64.g(arg1, i0);
        return arg1;
    }

    /** e([BI)[B */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.q6.Base64.f(arg1, i1, i0, arg2);
        return arg1;
    }

    /** f([BIII)[B */
    public static Object f(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q6.Base64$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.q6.Base64$c) o0).$init(arg4, o1);
                    arg4 = arg3 / 3;
                    arg4 = arg4 * 4;
                    i1 = ((api.q6.Base64$c) o0).f;
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = arg3 % 3;
                    if (i1 <= 0) { block = 8; continue; }
                case 2:
                    arg4 = arg4 + 4;
                    block = 8; continue;
                case 3:
                    i1 = arg3 % 3;
                    if (i1 == i3) { block = 7; continue; }
                case 4:
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    arg4 = arg4 + 3;
                    block = 8; continue;
                case 7:
                    arg4 = arg4 + 2;
                case 8:
                    i1 = ((api.q6.Base64$c) o0).g;
                    if (i1 == 0) { block = 14; continue; }
                case 9:
                    if (arg3 <= 0) { block = 14; continue; }
                case 10:
                    i1 = arg3 + -1;
                    i1 = i1 / 57;
                    i1 = i1 + i3;
                    i4 = ((api.q6.Base64$c) o0).h;
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    i1 = i1 * i2;
                    arg4 = arg4 + i1;
                case 14:
                    oA3 = new byte[arg4];
                    ((api.q6.Base64$a) o0).a = oA3;
                    ((api.q6.Base64$c) o0).a(arg1, arg2, arg3, i3);
                    arg1 = ((api.q6.Base64$a) o0).a;
                    return arg1;
            }
        }
    }

    /** g([BI)Ljava/lang/String; */
    public static Object g(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.String.$allocate();
                        arg1 = api.q6.Base64.e(arg1, arg2);
                        oA1 = "US-ASCII";
                        ((api.java.lang.String) o0).$init$2(arg1, oA1);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    oA1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }
}
