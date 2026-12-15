package lowered.io.sentry.vendor;

/** Base64.java (io.sentry.vendor.a) */
public final class Base64 {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a([BI)[B */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.io.sentry.vendor.Base64.b(arg1, i1, i0, arg2);
        return arg1;
    }

    /** b([BIII)[B */
    public static Object b(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.vendor.Base64$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.vendor.Base64$b) o0).$init(arg4, o1);
                    arg4 = arg3 / 3;
                    arg4 = arg4 * 4;
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).f;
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
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).g;
                    if (i1 == 0) { block = 14; continue; }
                case 9:
                    if (arg3 <= 0) { block = 14; continue; }
                case 10:
                    i1 = arg3 + -1;
                    i1 = i1 / 57;
                    i1 = i1 + i3;
                    i4 = ((api.io.sentry.vendor.Base64$b) o0).h;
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
                    ((api.io.sentry.vendor.Base64$a) o0).a = oA3;
                    ((api.io.sentry.vendor.Base64$b) o0).a(arg1, arg2, arg3, i3);
                    arg1 = ((api.io.sentry.vendor.Base64$a) o0).a;
                    return arg1;
            }
        }
    }

    /** c([BI)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.String.$allocate();
                        arg1 = api.io.sentry.vendor.Base64.a(arg1, arg2);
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
