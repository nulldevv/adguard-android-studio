package lowered.a0;

/** a0.a */
public final class a {
    /** La0/a$a; */
    public static Object x;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    public String k;
    public String l;
    public String m;
    /** Ljava/lang/Boolean; */
    public Object n;
    /** Ljava/lang/Boolean; */
    public Object o;
    /** Ljava/lang/Integer; */
    public Object p;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object q;
    /** Ljava/lang/Long; */
    public Object r;
    /** Ljava/lang/Long; */
    public Object s;
    public String t;
    /** Ljava/lang/Boolean; */
    public Object u;
    /** Ljava/lang/Integer; */
    public Object v;
    /** Ljava/lang/Integer; */
    public Object w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.a0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.a0.a$a) o0).$init(o1);
        api.a0.a.x = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = arg1;
        ((api.a0.a) o0).e = o1;
        o1 = arg2;
        ((api.a0.a) o0).i = o1;
        o1 = arg3;
        ((api.a0.a) o0).j = o1;
        o1 = arg4;
        ((api.a0.a) o0).k = o1;
        o1 = arg5;
        ((api.a0.a) o0).l = o1;
        o1 = arg6;
        ((api.a0.a) o0).m = o1;
        o1 = arg7;
        ((api.a0.a) o0).n = o1;
        o1 = arg8;
        ((api.a0.a) o0).o = o1;
        o1 = arg9;
        ((api.a0.a) o0).p = o1;
        o1 = arg10;
        ((api.a0.a) o0).q = o1;
        o1 = arg11;
        ((api.a0.a) o0).r = o1;
        o1 = arg12;
        ((api.a0.a) o0).s = o1;
        o1 = arg13;
        ((api.a0.a) o0).t = o1;
        o1 = arg14;
        ((api.a0.a) o0).u = o1;
        o1 = arg15;
        ((api.a0.a) o0).v = o1;
        o1 = arg16;
        ((api.a0.a) o0).w = o1;
        return;
    }

    /** b(La0/a;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)La0/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, int arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg18;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.a0.a) o0).e;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.a0.a) o0).i;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.a0.a) o0).j;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.a0.a) o0).k;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.a0.a) o0).l;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.a0.a) o0).m;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.a0.a) o0).n;
                    block = 21; continue;
                case 20:
                    o8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.a0.a) o0).o;
                    block = 24; continue;
                case 23:
                    o9 = arg9;
                case 24:
                    i10 = i1 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = ((api.a0.a) o0).p;
                    block = 27; continue;
                case 26:
                    o10 = arg10;
                case 27:
                    i11 = i1 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.a0.a) o0).q;
                    block = 30; continue;
                case 29:
                    o11 = arg11;
                case 30:
                    i12 = i1 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    o12 = ((api.a0.a) o0).r;
                    block = 33; continue;
                case 32:
                    o12 = arg12;
                case 33:
                    i13 = i1 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    o13 = ((api.a0.a) o0).s;
                    block = 36; continue;
                case 35:
                    o13 = arg13;
                case 36:
                    i14 = i1 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    o14 = ((api.a0.a) o0).t;
                    block = 39; continue;
                case 38:
                    o14 = arg14;
                case 39:
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.a0.a) o0).u;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.a0.a) o0).v;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    o1 = ((api.a0.a) o0).w;
                    block = 48; continue;
                case 47:
                    o1 = arg17;
                case 48:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    arg12 = o12;
                    arg13 = o13;
                    arg14 = o14;
                    arg16 = o15;
                    arg17 = o1;
                    o0 = ((api.a0.a) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17);
                    return o0;
            }
        }
    }

    /** a(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)La0/a; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        o8 = arg8;
        o9 = arg9;
        o10 = arg10;
        o11 = arg11;
        o12 = arg12;
        o13 = arg13;
        o14 = arg14;
        o15 = arg15;
        o16 = arg16;
        o17 = api.a0.a.$allocate();
        o0 = o17;
        ((api.a0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).l;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).m;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.a0.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.a0.a.class);
                    o1 = ((api.a0.a) self).e;
                    o3 = ((api.a0.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.a0.a) self).i;
                    o3 = ((api.a0.a) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.a0.a) self).j;
                    o3 = ((api.a0.a) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.a0.a) self).k;
                    o3 = ((api.a0.a) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.a0.a) self).l;
                    o3 = ((api.a0.a) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.a0.a) self).m;
                    o3 = ((api.a0.a) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.a0.a) self).n;
                    o3 = ((api.a0.a) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.a0.a) self).o;
                    o3 = ((api.a0.a) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.a0.a) self).p;
                    o3 = ((api.a0.a) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.a0.a) self).q;
                    o3 = ((api.a0.a) arg1).q;
                    if (o1 == o3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.a0.a) self).r;
                    o3 = ((api.a0.a) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.a0.a) self).s;
                    o3 = ((api.a0.a) arg1).s;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.a0.a) self).t;
                    o3 = ((api.a0.a) arg1).t;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.a0.a) self).u;
                    o3 = ((api.a0.a) arg1).u;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.a0.a) self).v;
                    o3 = ((api.a0.a) arg1).v;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.a0.a) self).w;
                    arg1 = ((api.a0.a) arg1).w;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).n;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).e;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).p;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a0.a) self).e;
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
                    o2 = ((api.a0.a) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).n;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).o;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).p;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).q;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).r;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).s;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).t;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).u;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).v;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.a0.a) self).w;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).t;
        return o0;
    }

    /** j()Ljava/lang/Boolean; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).o;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).i;
        return o0;
    }

    /** l()Lcom/adguard/android/storage/RoutingMode; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).q;
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).j;
        return o0;
    }

    /** n()Ljava/lang/Integer; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).v;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).u;
        return o0;
    }

    /** p()Ljava/lang/Integer; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).w;
        return o0;
    }

    /** q()Ljava/lang/Long; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).r;
        return o0;
    }

    /** r()Ljava/lang/Long; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.a) self).s;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.J.b.RemovedHtmlLogEnabled;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).i;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.ScriptletsDebuggingEnabled;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).j;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.ExcludedPackagesAndUids;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).k;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = api.J.b.ExcludedIPv4Routes;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).l;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = api.J.b.ExcludedIPv6Routes;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).m;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = api.J.b.IPv6FilteringEnabled;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).n;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.ReconfigureAutoProxyOnNetworkChange;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).o;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.ProxyPort;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).p;
                    ((api.f3.b) arg1).g(o0, o1);
                    o0 = api.J.b.VpnRevocationRecoveryDelay;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).r;
                    ((api.f3.b) arg1).c(o0, o1);
                    o0 = api.J.b.VpnRevocationRecoveryRescheduleDelay;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).s;
                    ((api.f3.b) arg1).c(o0, o1);
                    o0 = api.J.b.QuicBypassPackages;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).t;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = api.J.b.TcpKeepAliveProbes;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).u;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.TcpKeepAliveIdleTimeSeconds;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).v;
                    ((api.f3.b) arg1).g(o0, o1);
                    o0 = api.J.b.TcpKeepAliveTimeoutSeconds;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.a0.a) self).w;
                    ((api.f3.b) arg1).g(o0, o1);
                    o0 = ((api.a0.a) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.b.RoutingMode;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    o0 = ((api.a0.a) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.J.b.PortRanges;
                    o1 = ((api.J.b) o1).getIdentifier();
                    ((api.f3.b) arg1).m(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o0 = self;
        o1 = ((api.a0.a) o0).e;
        o2 = ((api.a0.a) o0).i;
        o3 = ((api.a0.a) o0).j;
        o4 = ((api.a0.a) o0).k;
        o5 = ((api.a0.a) o0).l;
        o6 = ((api.a0.a) o0).m;
        o7 = ((api.a0.a) o0).n;
        o8 = ((api.a0.a) o0).o;
        o9 = ((api.a0.a) o0).p;
        o10 = ((api.a0.a) o0).q;
        o11 = ((api.a0.a) o0).r;
        o12 = ((api.a0.a) o0).s;
        o13 = ((api.a0.a) o0).t;
        o14 = ((api.a0.a) o0).u;
        o15 = ((api.a0.a) o0).v;
        o16 = o15;
        o15 = ((api.a0.a) o0).w;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o17 = o15;
        o15 = "ProtectionSettingsImpExData(portRanges=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", removedHtmlLogEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", scriptletsDebuggingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", excludedPackagesAndUids=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o4);
        o1 = ", excludedIPv4Routes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o5);
        o1 = ", excludedIPv6Routes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o6);
        o1 = ", ipv6FilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", reconfigureAutoProxyOnNetworkChange=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", proxyPort=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", routingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", vpnRevocationRecoveryDelay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", vpnRevocationRecoveryRescheduleDelay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", quicBypassPackages=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o13);
        o1 = ", tcpKeepAliveProbes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", tcpKeepAliveIdleTimeSeconds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", tcpKeepAliveTimeoutSeconds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
