package lowered.G;

/** DnsRequestInfo.kt (G.a) */
public final class DnsRequestInfo {
    public String packageName;
    public String domain;
    public String requestUrl;
    public String requestType;
    public String answer;
    public String originalAnswer;
    public String upstream;
    public int elapsedTime;
    public long startTime;
    public long sent;
    public long received;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L;
        o0 = self;
        i15 = 2047;
        i16 = 0;
        o16 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        l11 = 0L;
        l13 = 0L;
        ((api.G.DnsRequestInfo) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, l9, l11, l13, i15, o16);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJ)V */
    public static void initialize$2(Object self, Object packageName, Object domain, Object requestUrl, Object requestType, Object answer, Object originalAnswer, Object upstream, int elapsedTime, long startTime, long sent, long received) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = "requestType";
        api.kotlin.jvm.internal.Intrinsics.g(requestType, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.DnsRequestInfo) self).packageName = packageName;
        ((api.G.DnsRequestInfo) self).domain = domain;
        ((api.G.DnsRequestInfo) self).requestUrl = requestUrl;
        ((api.G.DnsRequestInfo) self).requestType = requestType;
        ((api.G.DnsRequestInfo) self).answer = answer;
        ((api.G.DnsRequestInfo) self).originalAnswer = originalAnswer;
        ((api.G.DnsRequestInfo) self).upstream = upstream;
        ((api.G.DnsRequestInfo) self).elapsedTime = elapsedTime;
        ((api.G.DnsRequestInfo) self).startTime = startTime;
        ((api.G.DnsRequestInfo) self).sent = sent;
        ((api.G.DnsRequestInfo) self).received = received;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, long arg9, long arg10, long arg11, int arg12, Object arg13) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA9 = 0;
        long l10 = 0L, l12 = 0L, l14 = 0L, lA10 = 0L, lA12 = 0L, lA14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg12;
                    i1 = i0 & 1;
                    o2 = "";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o2;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i3 = i0 & 2;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = o4;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i5 = i0 & 4;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = o4;
                    block = 9; continue;
                case 8:
                    o5 = arg3;
                case 9:
                    i6 = i0 & 8;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = o4;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = o4;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o4 = arg7;
                case 21:
                    i8 = i0 & 128;
                    if (i8 == 0) { block = 23; continue; }
                case 22:
                    i8 = 0;
                    o8 = null;
                    block = 24; continue;
                case 23:
                    i8 = arg8;
                case 24:
                    i9 = i0 & 256;
                    l10 = 0L;
                    if (i9 == 0) { block = 26; continue; }
                case 25:
                    l12 = l10;
                    block = 27; continue;
                case 26:
                    l12 = arg9;
                case 27:
                    i9 = i0 & 512;
                    if (i9 == 0) { block = 29; continue; }
                case 28:
                    l14 = l10;
                    block = 30; continue;
                case 29:
                    l14 = arg10;
                case 30:
                    i0 = i0 & 1024;
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    l10 = arg11;
                case 33:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o5;
                    arg5 = o2;
                    arg6 = o6;
                    arg7 = o7;
                    oA8 = o4;
                    iA9 = i8;
                    lA10 = l12;
                    lA12 = l14;
                    lA14 = l10;
                    ((api.G.DnsRequestInfo) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, oA8, iA9, lA10, lA12, lA14);
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object getAnswer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).answer;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).domain;
        return o0;
    }

    /** c()I */
    public static int getElapsedTime(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.DnsRequestInfo) self).elapsedTime;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object getOriginalAnswer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).originalAnswer;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).packageName;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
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
                    i1 = (other instanceof api.G.DnsRequestInfo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.DnsRequestInfo.class);
                    o1 = ((api.G.DnsRequestInfo) self).packageName;
                    o3 = ((api.G.DnsRequestInfo) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.DnsRequestInfo) self).domain;
                    o3 = ((api.G.DnsRequestInfo) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.DnsRequestInfo) self).requestUrl;
                    o3 = ((api.G.DnsRequestInfo) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.DnsRequestInfo) self).requestType;
                    o3 = ((api.G.DnsRequestInfo) other).requestType;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.DnsRequestInfo) self).answer;
                    o3 = ((api.G.DnsRequestInfo) other).answer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.G.DnsRequestInfo) self).originalAnswer;
                    o3 = ((api.G.DnsRequestInfo) other).originalAnswer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.DnsRequestInfo) self).upstream;
                    o3 = ((api.G.DnsRequestInfo) other).upstream;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.G.DnsRequestInfo) self).elapsedTime;
                    i3 = ((api.G.DnsRequestInfo) other).elapsedTime;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.G.DnsRequestInfo) self).startTime;
                    l5 = ((api.G.DnsRequestInfo) other).startTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    l3 = ((api.G.DnsRequestInfo) self).sent;
                    l5 = ((api.G.DnsRequestInfo) other).sent;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.G.DnsRequestInfo) self).received;
                    l5 = ((api.G.DnsRequestInfo) other).received;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long getReceived(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.DnsRequestInfo) self).received;
        return l0;
    }

    /** g()Ljava/lang/String; */
    public static Object getRequestType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).requestType;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).requestUrl;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.DnsRequestInfo) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).domain;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).requestUrl;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).requestType;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).answer;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).originalAnswer;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.DnsRequestInfo) self).upstream;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.G.DnsRequestInfo) self).elapsedTime;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.DnsRequestInfo) self).startTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.DnsRequestInfo) self).sent;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.DnsRequestInfo) self).received;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()J */
    public static long getSent(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.DnsRequestInfo) self).sent;
        return l0;
    }

    /** j()J */
    public static long getStartTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.DnsRequestInfo) self).startTime;
        return l0;
    }

    /** k()Ljava/lang/String; */
    public static Object getUpstream(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.DnsRequestInfo) self).upstream;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o15 = null;
        int i8 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L;
        o0 = self;
        o1 = ((api.G.DnsRequestInfo) o0).packageName;
        o2 = ((api.G.DnsRequestInfo) o0).domain;
        o3 = ((api.G.DnsRequestInfo) o0).requestUrl;
        o4 = ((api.G.DnsRequestInfo) o0).requestType;
        o5 = ((api.G.DnsRequestInfo) o0).answer;
        o6 = ((api.G.DnsRequestInfo) o0).originalAnswer;
        o7 = ((api.G.DnsRequestInfo) o0).upstream;
        i8 = ((api.G.DnsRequestInfo) o0).elapsedTime;
        l9 = ((api.G.DnsRequestInfo) o0).startTime;
        l11 = ((api.G.DnsRequestInfo) o0).sent;
        l13 = ((api.G.DnsRequestInfo) o0).received;
        o15 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o15).$init();
        o0 = "DnsRequestInfo(packageName=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o1);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o2);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o3);
        o0 = ", requestType=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o4);
        o0 = ", answer=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o5);
        o0 = ", originalAnswer=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o6);
        o0 = ", upstream=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(o7);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(i8);
        o0 = ", startTime=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(l9);
        o0 = ", sent=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(l11);
        o0 = ", received=";
        ((api.java.lang.StringBuilder) o15).append(o0);
        ((api.java.lang.StringBuilder) o15).append(l13);
        o0 = ")";
        ((api.java.lang.StringBuilder) o15).append(o0);
        o0 = ((api.java.lang.StringBuilder) o15).$toString();
        return o0;
    }
}
