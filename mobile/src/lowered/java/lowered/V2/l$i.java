package lowered.V2;

/** V2.l$i */
public final class l$i {
    public long a;
    public String b;
    public String c;
    public String d;
    /** LV2/l$j; */
    public Object e;
    public long f;
    public boolean g;
    public boolean h;

    /** <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "viewState";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.V2.l$i) self).a = arg1;
        ((api.V2.l$i) self).b = arg2;
        ((api.V2.l$i) self).c = arg3;
        ((api.V2.l$i) self).d = arg4;
        ((api.V2.l$i) self).e = arg5;
        ((api.V2.l$i) self).f = arg6;
        ((api.V2.l$i) self).g = arg7;
        ((api.V2.l$i) self).h = arg8;
        return;
    }

    /** <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6, int arg7, int arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i10 = 0, i11 = 0;
        long l2 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i11 = i0;
                    block = 3; continue;
                case 2:
                    i11 = arg8;
                case 3:
                    o1 = self;
                    l2 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    l8 = arg6;
                    i10 = arg7;
                    ((api.V2.l$i) o1).$init(l2, o4, o5, o6, o7, l8, i10, i11);
                    return;
            }
        }
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.V2.l$i) self).a;
        return l0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.l$i) self).g;
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l$i) self).b;
        return o0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.V2.l$i) self).f;
        return l0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l$i) self).d;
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
                    i1 = (arg1 instanceof api.V2.l$i ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.V2.l$i.class);
                    l3 = ((api.V2.l$i) self).a;
                    l5 = ((api.V2.l$i) arg1).a;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.V2.l$i) self).b;
                    o3 = ((api.V2.l$i) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.V2.l$i) self).c;
                    o3 = ((api.V2.l$i) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.V2.l$i) self).d;
                    o3 = ((api.V2.l$i) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.V2.l$i) self).e;
                    o3 = ((api.V2.l$i) arg1).e;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.V2.l$i) self).f;
                    l5 = ((api.V2.l$i) arg1).f;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.V2.l$i) self).g;
                    i3 = ((api.V2.l$i) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.V2.l$i) self).h;
                    iA1 = ((api.V2.l$i) arg1).h;
                    if (i1 == iA1) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l$i) self).c;
        return o0;
    }

    /** g()LV2/l$j; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l$i) self).e;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.l$i) self).h;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.V2.l$i) self).a;
                    i0 = api.java.lang.Long.$hashCode(l0);
                    i0 = i0 * 31;
                    o1 = ((api.V2.l$i) self).b;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V2.l$i) self).c;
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
                    o1 = ((api.V2.l$i) self).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o1 = ((api.V2.l$i) self).e;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.V2.l$i) self).f;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.V2.l$i) self).g;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.V2.l$i) self).h;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        int i8 = 0, i9 = 0;
        long l0 = 0L, l6 = 0L;
        l0 = ((api.V2.l$i) self).a;
        o2 = ((api.V2.l$i) self).b;
        o3 = ((api.V2.l$i) self).c;
        o4 = ((api.V2.l$i) self).d;
        o5 = ((api.V2.l$i) self).e;
        l6 = ((api.V2.l$i) self).f;
        i8 = ((api.V2.l$i) self).g;
        i9 = ((api.V2.l$i) self).h;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "FilteringLogToShow(eventId=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append(l0);
        o0 = ", packageName=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o2);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o3);
        o0 = ", summary=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o4);
        o0 = ", viewState=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = ", startedTime=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l6);
        o0 = ", highContrastTheme=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i8);
        o0 = ", isFailed=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
