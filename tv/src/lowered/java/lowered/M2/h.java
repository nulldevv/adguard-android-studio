package lowered.M2;

/** M2.h */
public final class h {
    /** Ljava/lang/Boolean; */
    public Object e;
    /** LM2/f; */
    public Object i;
    /** LM2/l; */
    public Object j;
    /** LM2/a; */
    public Object k;
    /** LM2/q; */
    public Object l;
    /** LM2/e; */
    public Object m;
    /** LM2/k; */
    public Object n;
    public String o;
    public String p;
    public String q;
    public String r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        i12 = 2047;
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
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o0 = self;
        ((api.M2.h) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        return;
    }

    /** <init>(Ljava/lang/Boolean;LM2/f;LM2/l;LM2/a;LM2/q;LM2/e;LM2/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M2.h) self).e = arg1;
        ((api.M2.h) self).i = arg2;
        ((api.M2.h) self).j = arg3;
        ((api.M2.h) self).k = arg4;
        ((api.M2.h) self).l = arg5;
        ((api.M2.h) self).m = arg6;
        ((api.M2.h) self).n = arg7;
        ((api.M2.h) self).o = arg8;
        ((api.M2.h) self).p = arg9;
        ((api.M2.h) self).q = arg10;
        ((api.M2.h) self).r = arg11;
        return;
    }

    /** <init>(Ljava/lang/Boolean;LM2/f;LM2/l;LM2/a;LM2/q;LM2/e;LM2/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, int arg12, Object arg13) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg12;
                    i1 = i0 & 1;
                    i2 = 0;
                    o2 = null;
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
                    o4 = o2;
                    block = 9; continue;
                case 8:
                    o4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o2;
                    block = 12; continue;
                case 11:
                    o5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = o2;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = o2;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = o2;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = o2;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = o2;
                    block = 27; continue;
                case 26:
                    o10 = arg9;
                case 27:
                    i11 = i0 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = o2;
                    block = 30; continue;
                case 29:
                    o11 = arg10;
                case 30:
                    i0 = i0 & 1024;
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    o2 = arg11;
                case 33:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    oA12 = o2;
                    ((api.M2.h) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, oA12);
                    return;
            }
        }
    }

    /** a()LM2/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).k;
        return o0;
    }

    /** b()LM2/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).m;
        return o0;
    }

    /** c()LM2/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).i;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).e;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).o;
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
                    i1 = (arg1 instanceof api.M2.h ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.M2.h.class);
                    o1 = ((api.M2.h) self).e;
                    o3 = ((api.M2.h) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.M2.h) self).i;
                    o3 = ((api.M2.h) arg1).i;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.M2.h) self).j;
                    o3 = ((api.M2.h) arg1).j;
                    if (o1 == o3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.M2.h) self).k;
                    o3 = ((api.M2.h) arg1).k;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.M2.h) self).l;
                    o3 = ((api.M2.h) arg1).l;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.M2.h) self).m;
                    o3 = ((api.M2.h) arg1).m;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.M2.h) self).n;
                    o3 = ((api.M2.h) arg1).n;
                    if (o1 == o3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.M2.h) self).o;
                    o3 = ((api.M2.h) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.M2.h) self).p;
                    o3 = ((api.M2.h) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.M2.h) self).q;
                    o3 = ((api.M2.h) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.M2.h) self).r;
                    arg1 = ((api.M2.h) arg1).r;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()LM2/k; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).n;
        return o0;
    }

    /** g()LM2/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).j;
        return o0;
    }

    /** h()LM2/q; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.h) self).l;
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
                    o0 = ((api.M2.h) self).e;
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
                    o2 = ((api.M2.h) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).n;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).o;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).p;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).q;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.M2.h) self).r;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 33:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i(LM2/f;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.M2.h) self).i = arg1;
        return;
    }

    /** j(LM2/k;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.M2.h) self).n = arg1;
        return;
    }

    /** k(LM2/l;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.M2.h) self).j = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = ((api.M2.h) self).e;
        o1 = ((api.M2.h) self).i;
        o2 = ((api.M2.h) self).j;
        o3 = ((api.M2.h) self).k;
        o4 = ((api.M2.h) self).l;
        o5 = ((api.M2.h) self).m;
        o6 = ((api.M2.h) self).n;
        o7 = ((api.M2.h) self).o;
        o8 = ((api.M2.h) self).p;
        o9 = ((api.M2.h) self).q;
        o10 = ((api.M2.h) self).r;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "EventPropertiesBundle(loggedIn=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append$2(o0);
        o0 = ", licenseStatus=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o1);
        o0 = ", subscriptionDuration=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o2);
        o0 = ", appExclusions=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", websiteExclusions=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", killSwitch=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o5);
        o0 = ", retentionCohort=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o6);
        o0 = ", operatingMode=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", experiment1=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o8);
        o0 = ", experiment2=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o9);
        o0 = ", experiment3=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
