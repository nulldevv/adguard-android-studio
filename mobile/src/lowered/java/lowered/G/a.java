package lowered.G;

/** G.a */
public final class a {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h;
    public long i;
    public long j;
    public long k;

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
        ((api.G.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, l9, l11, l13, i15, o16);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJ)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, long arg9, long arg10, long arg11) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requestType";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.a) self).a = arg1;
        ((api.G.a) self).b = arg2;
        ((api.G.a) self).c = arg3;
        ((api.G.a) self).d = arg4;
        ((api.G.a) self).e = arg5;
        ((api.G.a) self).f = arg6;
        ((api.G.a) self).g = arg7;
        ((api.G.a) self).h = arg8;
        ((api.G.a) self).i = arg9;
        ((api.G.a) self).j = arg10;
        ((api.G.a) self).k = arg11;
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
                    ((api.G.a) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, oA8, iA9, lA10, lA12, lA14);
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).e;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).b;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.a) self).h;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).f;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).a;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.G.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.a.class);
                    o1 = ((api.G.a) self).a;
                    o3 = ((api.G.a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.a) self).b;
                    o3 = ((api.G.a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.a) self).c;
                    o3 = ((api.G.a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.a) self).d;
                    o3 = ((api.G.a) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.a) self).e;
                    o3 = ((api.G.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.G.a) self).f;
                    o3 = ((api.G.a) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.a) self).g;
                    o3 = ((api.G.a) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.G.a) self).h;
                    i3 = ((api.G.a) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.G.a) self).i;
                    l5 = ((api.G.a) arg1).i;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    l3 = ((api.G.a) self).j;
                    l5 = ((api.G.a) arg1).j;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.G.a) self).k;
                    l5 = ((api.G.a) arg1).k;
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
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.a) self).k;
        return l0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).d;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).c;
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
                    o0 = ((api.G.a) self).a;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.a) self).b;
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
                    o1 = ((api.G.a) self).c;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.a) self).d;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.a) self).e;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.a) self).f;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.a) self).g;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.G.a) self).h;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.a) self).i;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.a) self).j;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.a) self).k;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()J */
    public static long i(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.a) self).j;
        return l0;
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.a) self).i;
        return l0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.a) self).g;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o15 = null;
        int i8 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L;
        o0 = self;
        o1 = ((api.G.a) o0).a;
        o2 = ((api.G.a) o0).b;
        o3 = ((api.G.a) o0).c;
        o4 = ((api.G.a) o0).d;
        o5 = ((api.G.a) o0).e;
        o6 = ((api.G.a) o0).f;
        o7 = ((api.G.a) o0).g;
        i8 = ((api.G.a) o0).h;
        l9 = ((api.G.a) o0).i;
        l11 = ((api.G.a) o0).j;
        l13 = ((api.G.a) o0).k;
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
