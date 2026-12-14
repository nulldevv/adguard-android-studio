package lowered.I2;

/** I2.W$f */
public final class W$f {
    /** LH/C; */
    public Object a;
    public long b;
    /** Ljava/util/List; */
    public Object c;
    public String d;
    /** LI2/W$c; */
    public Object e;
    /** LX4/a; */
    public Object f;
    public boolean g;
    public boolean h;

    /** <init>(LH/C;JLjava/util/List;Ljava/lang/String;LI2/W$c;LX4/a;ZZ)V */
    public static void initialize(Object self, Object arg1, long arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "appNames";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "firewallState";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.W$f) self).a = arg1;
        ((api.I2.W$f) self).b = arg2;
        ((api.I2.W$f) self).c = arg3;
        ((api.I2.W$f) self).d = arg4;
        ((api.I2.W$f) self).e = arg5;
        ((api.I2.W$f) self).f = arg6;
        ((api.I2.W$f) self).g = arg7;
        ((api.I2.W$f) self).h = arg8;
        return;
    }

    /** a()LH/C; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.W$f) self).a;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.W$f) self).c;
        return o0;
    }

    /** c()LX4/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.W$f) self).f;
        return o0;
    }

    /** d()LI2/W$c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.W$f) self).e;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.W$f) self).g;
        return i0;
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
                    i1 = (arg1 instanceof api.I2.W$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.W$f.class);
                    o1 = ((api.I2.W$f) self).a;
                    o3 = ((api.I2.W$f) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.I2.W$f) self).b;
                    l5 = ((api.I2.W$f) arg1).b;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.W$f) self).c;
                    o3 = ((api.I2.W$f) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.W$f) self).d;
                    o3 = ((api.I2.W$f) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.W$f) self).e;
                    o3 = ((api.I2.W$f) arg1).e;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I2.W$f) self).f;
                    o3 = ((api.I2.W$f) arg1).f;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.W$f) self).g;
                    i3 = ((api.I2.W$f) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.W$f) self).h;
                    iA1 = ((api.I2.W$f) arg1).h;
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
        o0 = ((api.I2.W$f) self).d;
        return o0;
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.I2.W$f) self).b;
        return l0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.W$f) self).h;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        o0 = ((api.I2.W$f) self).a;
        i0 = ((api.H.C) o0).$hashCode();
        i0 = i0 * 31;
        l1 = ((api.I2.W$f) self).b;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.W$f) self).c;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.W$f) self).d;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.W$f) self).e;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.W$f) self).f;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.W$f) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.W$f) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i7 = 0, i8 = 0;
        long l1 = 0L;
        o0 = ((api.I2.W$f) self).a;
        l1 = ((api.I2.W$f) self).b;
        o3 = ((api.I2.W$f) self).c;
        o4 = ((api.I2.W$f) self).d;
        o5 = ((api.I2.W$f) self).e;
        o6 = ((api.I2.W$f) self).f;
        i7 = ((api.I2.W$f) self).g;
        i8 = ((api.I2.W$f) self).h;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "QuickActionCardInfo(activity=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append$2(o0);
        o0 = ", timeStamp=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(l1);
        o0 = ", appNames=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o3);
        o0 = ", packageName=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o4);
        o0 = ", firewallState=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o5);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o6);
        o0 = ", notificationEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i7);
        o0 = ", isTemporaryAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }
}
