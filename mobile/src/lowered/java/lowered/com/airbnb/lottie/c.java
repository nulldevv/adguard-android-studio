package lowered.com.airbnb.lottie;

/** L.java (com.airbnb.lottie.c) */
public final class c {
    public static boolean a;
    public static boolean b;
    /** [Ljava/lang/String; */
    public static String[] c;
    /** [J */
    public static long[] d;
    public static int e;
    public static int f;
    /** LV5/f; */
    public static Object g;
    /** LV5/e; */
    public static Object h;
    /** LV5/h; */
    public static volatile Object i;
    /** LV5/g; */
    public static volatile Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.airbnb.lottie.c.b;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.com.airbnb.lottie.c.e;
                    i1 = 20;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    iA0 = api.com.airbnb.lottie.c.f;
                    iA0 = iA0 + 1;
                    api.com.airbnb.lottie.c.f = iA0;
                    return;
                case 4:
                    o1 = api.com.airbnb.lottie.c.c;
                    ((Object[]) o1)[i0] = arg1;
                    o1 = api.com.airbnb.lottie.c.d;
                    l2 = api.java.lang.System.nanoTime();
                    ((long[]) o1)[i0] = l2;
                    api.androidx.core.os.TraceCompat.beginSection(arg1);
                    iA0 = api.com.airbnb.lottie.c.e;
                    iA0 = iA0 + 1;
                    api.com.airbnb.lottie.c.e = iA0;
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)F */
    public static float b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.airbnb.lottie.c.f;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    api.com.airbnb.lottie.c.f = i0;
                    return Float.intBitsToFloat(i1);
                case 2:
                    i0 = api.com.airbnb.lottie.c.b;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    i0 = api.com.airbnb.lottie.c.e;
                    i0 = i0 + -1;
                    api.com.airbnb.lottie.c.e = i0;
                    i1 = -1;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    o1 = api.com.airbnb.lottie.c.c;
                    o0 = ((Object[]) o1)[i0];
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    api.androidx.core.os.TraceCompat.endSection();
                    l0 = api.java.lang.System.nanoTime();
                    arg1 = api.com.airbnb.lottie.c.d;
                    i2 = api.com.airbnb.lottie.c.e;
                    l2 = ((long[]) arg1)[i2];
                    l0 = l0 - l2;
                    iA0 = Float.floatToRawIntBits((float) l0);
                    i0 = 0x49742400;
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(iA0);
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unbalanced trace call ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ". Expected ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = api.com.airbnb.lottie.c.c;
                    i2 = api.com.airbnb.lottie.c.e;
                    arg1 = ((Object[]) arg1)[i2];
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Can\'t end trace section. There are none.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Landroid/content/Context;)LV5/g; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = api.com.airbnb.lottie.c.j;
                    if (o0 != null) { block = 11; continue; }
                case 1:
                    o1 = api.V5.NetworkCache.class;
                    bridge.Runtime.lock(o1);
                case 2:
                    try {
                        o0 = api.com.airbnb.lottie.c.j;
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = api.V5.NetworkCache.$allocate();
                        o2 = api.com.airbnb.lottie.c.h;
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = api.com.airbnb.lottie.c$a.$allocate();
                        ((api.com.airbnb.lottie.c$a) o2).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.V5.NetworkCache) o0).$init(o2);
                        api.com.airbnb.lottie.c.j = o0;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    return o0;
            }
        }
    }

    /** d(Landroid/content/Context;)LV5/h; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.c.i;
                    if (o0 != null) { block = 11; continue; }
                case 1:
                    o1 = api.V5.NetworkFetcher.class;
                    bridge.Runtime.lock(o1);
                case 2:
                    try {
                        o0 = api.com.airbnb.lottie.c.i;
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = api.V5.NetworkFetcher.$allocate();
                        arg1 = api.com.airbnb.lottie.c.c(arg1);
                        o2 = api.com.airbnb.lottie.c.g;
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = api.V5.DefaultLottieNetworkFetcher.$allocate();
                        ((api.V5.DefaultLottieNetworkFetcher) o2).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.V5.NetworkFetcher) o0).$init(arg1, o2);
                        api.com.airbnb.lottie.c.i = o0;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    return o0;
            }
        }
    }
}
