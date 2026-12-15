package lowered.T2;

/** HttpRequestOptions.kt (T2.k) */
public final class HttpRequestOptions {
    /** LT2/k$a; */
    public static Object f;
    /** LT2/k; */
    public static Object g;
    /** Ljava/lang/Integer; */
    public Object readTimeoutMs;
    /** Ljava/lang/Integer; */
    public Object connectTimeoutMs;
    public long responseSizeLimitBytes;
    public String fallbackDomain;
    public boolean expectSuccess;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l5 = 0L;
        o0 = api.T2.HttpRequestOptions$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T2.HttpRequestOptions$a) o0).$init(o1);
        api.T2.HttpRequestOptions.f = o0;
        o0 = api.T2.HttpRequestOptions.$allocate();
        i9 = 31;
        i10 = 0;
        o10 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        l5 = 0L;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o2 = o0;
        ((api.T2.HttpRequestOptions) o2).$init(o3, o4, l5, o7, i8, i9, o10);
        api.T2.HttpRequestOptions.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l3 = 0L;
        i7 = 31;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.T2.HttpRequestOptions) o0).$init(o1, o2, l3, o5, i6, i7, o8);
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Z)V */
    public static void initialize$2(Object self, Object readTimeoutMs, Object connectTimeoutMs, long responseSizeLimitBytes, Object fallbackDomain, int expectSuccess) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T2.HttpRequestOptions) self).readTimeoutMs = readTimeoutMs;
        ((api.T2.HttpRequestOptions) self).connectTimeoutMs = connectTimeoutMs;
        ((api.T2.HttpRequestOptions) self).responseSizeLimitBytes = responseSizeLimitBytes;
        ((api.T2.HttpRequestOptions) self).fallbackDomain = fallbackDomain;
        ((api.T2.HttpRequestOptions) self).expectSuccess = expectSuccess;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, long arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA6 = null;
        int i0 = 0, iA1 = 0, iA8 = 0;
        long l2 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg7 = o0;
                    block = 3; continue;
                case 2:
                    arg7 = arg1;
                case 3:
                    iA1 = arg6 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    iA1 = arg6 & 4;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg3 = -1L;
                case 8:
                    l2 = arg3;
                    iA1 = arg6 & 8;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = arg4;
                case 11:
                    iA1 = arg6 & 16;
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg5 = 0;
                    oA6 = null;
                case 13:
                    arg6 = arg5;
                    arg1 = self;
                    arg2 = arg7;
                    oA3 = o1;
                    lA4 = l2;
                    oA6 = o0;
                    ((api.T2.HttpRequestOptions) arg1).$init(arg2, oA3, lA4, oA6, arg6);
                    return;
            }
        }
    }

    /** a()LT2/k; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.T2.HttpRequestOptions.g;
        return o0;
    }

    /** c(LT2/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LT2/k; */
    public static Object c(Object arg1, Object arg2, Object arg3, long arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o2 = null, oA3 = null, oA4 = null, oA7 = null;
        int i3 = 0, iA2 = 0, iA8 = 0;
        long l0 = 0L, lA5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.T2.HttpRequestOptions) arg1).readTimeoutMs;
                case 2:
                    iA8 = arg7 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.T2.HttpRequestOptions) arg1).connectTimeoutMs;
                case 4:
                    arg8 = arg3;
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.T2.HttpRequestOptions) arg1).responseSizeLimitBytes;
                case 6:
                    l0 = arg4;
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.T2.HttpRequestOptions) arg1).fallbackDomain;
                case 8:
                    o2 = arg5;
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.T2.HttpRequestOptions) arg1).expectSuccess;
                case 10:
                    i3 = arg6;
                    arg3 = arg1;
                    oA3 = arg2;
                    oA4 = arg8;
                    lA5 = l0;
                    oA7 = o2;
                    iA8 = i3;
                    arg1 = ((api.T2.HttpRequestOptions) arg3).b(oA3, oA4, lA5, oA7, iA8);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Z)LT2/k; */
    public static Object b(Object self, Object readTimeoutMs, Object connectTimeoutMs, long responseSizeLimitBytes, Object fallbackDomain, int expectSuccess) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i6 = 0;
        long l3 = 0L;
        o7 = api.T2.HttpRequestOptions.$allocate();
        o0 = o7;
        o1 = readTimeoutMs;
        o2 = connectTimeoutMs;
        l3 = responseSizeLimitBytes;
        o5 = fallbackDomain;
        i6 = expectSuccess;
        ((api.T2.HttpRequestOptions) o0).$init(o1, o2, l3, o5, i6);
        return o7;
    }

    /** d()Ljava/lang/Integer; */
    public static Object getConnectTimeoutMs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.HttpRequestOptions) self).connectTimeoutMs;
        return o0;
    }

    /** e()Z */
    public static int getExpectSuccess(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.T2.HttpRequestOptions) self).expectSuccess;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.T2.HttpRequestOptions ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.T2.HttpRequestOptions.class);
                    o1 = ((api.T2.HttpRequestOptions) self).readTimeoutMs;
                    o3 = ((api.T2.HttpRequestOptions) other).readTimeoutMs;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.T2.HttpRequestOptions) self).connectTimeoutMs;
                    o3 = ((api.T2.HttpRequestOptions) other).connectTimeoutMs;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.T2.HttpRequestOptions) self).responseSizeLimitBytes;
                    l5 = ((api.T2.HttpRequestOptions) other).responseSizeLimitBytes;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.T2.HttpRequestOptions) self).fallbackDomain;
                    o3 = ((api.T2.HttpRequestOptions) other).fallbackDomain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.T2.HttpRequestOptions) self).expectSuccess;
                    iA1 = ((api.T2.HttpRequestOptions) other).expectSuccess;
                    if (i1 == iA1) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getFallbackDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.HttpRequestOptions) self).fallbackDomain;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getReadTimeoutMs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.HttpRequestOptions) self).readTimeoutMs;
        return o0;
    }

    /** h()J */
    public static long getResponseSizeLimitBytes(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.T2.HttpRequestOptions) self).responseSizeLimitBytes;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T2.HttpRequestOptions) self).readTimeoutMs;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.T2.HttpRequestOptions) self).connectTimeoutMs;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l2 = ((api.T2.HttpRequestOptions) self).responseSizeLimitBytes;
                    i2 = api.java.lang.Long.$hashCode(l2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T2.HttpRequestOptions) self).fallbackDomain;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.T2.HttpRequestOptions) self).expectSuccess;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        long l2 = 0L;
        o0 = ((api.T2.HttpRequestOptions) self).readTimeoutMs;
        o1 = ((api.T2.HttpRequestOptions) self).connectTimeoutMs;
        l2 = ((api.T2.HttpRequestOptions) self).responseSizeLimitBytes;
        o4 = ((api.T2.HttpRequestOptions) self).fallbackDomain;
        i5 = ((api.T2.HttpRequestOptions) self).expectSuccess;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "HttpRequestOptions(readTimeoutMs=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", connectTimeoutMs=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", responseSizeLimitBytes=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(l2);
        o0 = ", fallbackDomain=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o4);
        o0 = ", expectSuccess=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
