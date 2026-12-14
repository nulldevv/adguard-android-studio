package lowered.E;

/** E.h$r */
public final class h$r {
    public String i;
    public String j;
    public String k;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object l;
    public String m;
    public String n;
    public String o;
    public String p;
    public long q;
    /** Ljava/util/EnumSet; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l9 = 0L;
        i12 = 1023;
        i13 = 0;
        o13 = null;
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
        i11 = 0;
        o11 = null;
        o0 = self;
        ((api.E.h$r) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, l9, o11, i12, o13);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, long arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "htmlElementName";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "htmlElement";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.h$r) self).i = arg1;
        ((api.E.h$r) self).j = arg2;
        ((api.E.h$r) self).k = arg3;
        ((api.E.h$r) self).l = arg4;
        ((api.E.h$r) self).m = arg5;
        ((api.E.h$r) self).n = arg6;
        ((api.E.h$r) self).o = arg7;
        ((api.E.h$r) self).p = arg8;
        ((api.E.h$r) self).q = arg9;
        ((api.E.h$r) self).r = arg10;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, long arg9, Object arg10, int arg11, Object arg12) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA9 = null, oA12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l10 = 0L, lA10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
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
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = o2;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    i4 = i0 & 8;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o4 = o5;
                    block = 12; continue;
                case 11:
                    o4 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = o5;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = o5;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = o5;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = o5;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    l10 = 0L;
                    block = 27; continue;
                case 26:
                    l10 = arg9;
                case 27:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    o5 = arg10;
                case 30:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o2;
                    arg5 = o4;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    oA9 = o9;
                    lA10 = l10;
                    oA12 = o5;
                    ((api.E.h$r) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, oA9, lA10, oA12);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/filter/NativeFilterRule; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).l;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).m;
        return o0;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.h$r) self).q;
        return l0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).p;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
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
                    i1 = (arg1 instanceof api.E.h$r ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.E.h$r.class);
                    o1 = ((api.E.h$r) self).i;
                    o3 = ((api.E.h$r) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.h$r) self).j;
                    o3 = ((api.E.h$r) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E.h$r) self).k;
                    o3 = ((api.E.h$r) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.h$r) self).l;
                    o3 = ((api.E.h$r) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.E.h$r) self).m;
                    o3 = ((api.E.h$r) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.E.h$r) self).n;
                    o3 = ((api.E.h$r) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.E.h$r) self).o;
                    o3 = ((api.E.h$r) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.E.h$r) self).p;
                    o3 = ((api.E.h$r) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.E.h$r) self).q;
                    l5 = ((api.E.h$r) arg1).q;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.E.h$r) self).r;
                    arg1 = ((api.E.h$r) arg1).r;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).j;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).i;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).o;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.h$r) self).i;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).j;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).k;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).l;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).m;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).n;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).o;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).p;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.E.h$r) self).q;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$r) self).r;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).n;
        return o0;
    }

    /** j()Ljava/util/EnumSet; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$r) self).r;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null;
        long l8 = 0L;
        o0 = ((api.E.h$r) self).i;
        o1 = ((api.E.h$r) self).j;
        o2 = ((api.E.h$r) self).k;
        o3 = ((api.E.h$r) self).l;
        o4 = ((api.E.h$r) self).m;
        o5 = ((api.E.h$r) self).n;
        o6 = ((api.E.h$r) self).o;
        o7 = ((api.E.h$r) self).p;
        l8 = ((api.E.h$r) self).q;
        o10 = ((api.E.h$r) self).r;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "RemovedHtmlElement(packageName=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ", htmlElementName=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o1);
        o0 = ", htmlElement=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o2);
        o0 = ", appliedRule=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", blockedUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o4);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o5);
        o0 = ", referrerUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o6);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(l8);
        o0 = ", resourceTypes=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
