package lowered.I2;

/** I2.k$d */
public final class k$d {
    /** Lh/d$d; */
    public Object a;
    /** LX4/a; */
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    /** <init>(Lh/d$d;LX4/a;ZZZZZZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null;
        o0 = "app";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "iconColorStrategy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.k$d) self).a = arg1;
        ((api.I2.k$d) self).b = arg2;
        ((api.I2.k$d) self).c = arg3;
        ((api.I2.k$d) self).d = arg4;
        ((api.I2.k$d) self).e = arg5;
        ((api.I2.k$d) self).f = arg6;
        ((api.I2.k$d) self).g = arg7;
        ((api.I2.k$d) self).h = arg8;
        ((api.I2.k$d) self).i = arg9;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).e;
        return i0;
    }

    /** b()Lh/d$d; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k$d) self).a;
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).f;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).i;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).g;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.k$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.k$d.class);
                    o1 = ((api.I2.k$d) self).a;
                    o3 = ((api.I2.k$d) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.k$d) self).b;
                    o3 = ((api.I2.k$d) arg1).b;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.k$d) self).c;
                    i3 = ((api.I2.k$d) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.k$d) self).d;
                    i3 = ((api.I2.k$d) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.k$d) self).e;
                    i3 = ((api.I2.k$d) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.k$d) self).f;
                    i3 = ((api.I2.k$d) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.k$d) self).g;
                    i3 = ((api.I2.k$d) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.k$d) self).h;
                    i3 = ((api.I2.k$d) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.k$d) self).i;
                    iA1 = ((api.I2.k$d) arg1).i;
                    if (i1 == iA1) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    return i0;
            }
        }
    }

    /** f()LX4/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k$d) self).b;
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).h;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k$d) self).c;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.k$d) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.k$d) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.k$d) self).i;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.I2.k$d) self).a;
        o1 = ((api.I2.k$d) self).b;
        i2 = ((api.I2.k$d) self).c;
        i3 = ((api.I2.k$d) self).d;
        i4 = ((api.I2.k$d) self).e;
        i5 = ((api.I2.k$d) self).f;
        i6 = ((api.I2.k$d) self).g;
        i7 = ((api.I2.k$d) self).h;
        i8 = ((api.I2.k$d) self).i;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "AppToShow(app=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append$2(o0);
        o0 = ", iconColorStrategy=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o1);
        o0 = ", trafficRoutingEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i2);
        o0 = ", blockAdsAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i3);
        o0 = ", adBlockingEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i4);
        o0 = ", filterTrafficAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i5);
        o0 = ", httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i6);
        o0 = ", proxyEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i7);
        o0 = ", firewallEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }
}
