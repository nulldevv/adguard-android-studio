package lowered.com.adguard.android.management.filtering;

/** com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b */
public final class ClientHelloSplitStrategy$Companion$b {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.SplitStrategy.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.corelibs.proxy.SplitStrategy.TCP_FIXED;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.corelibs.proxy.SplitStrategy.FIXED;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_START;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_END;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i5 = 5;
                case 9:
                    try {
                        o6 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_MIDDLE;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    i6 = 6;
                case 11:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_RANDOM;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b.a = o0;
                    o0 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 13:
                    try {
                        o7 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.Fixed;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniStart;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniEnd;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniMiddle;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniRandom;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b.b = o0;
                    return;
            }
        }
    }
}
