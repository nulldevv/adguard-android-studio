package lowered.I2;

/** I2.B$f */
public final class B$f {
    public boolean a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    public boolean d;
    public boolean e;
    /** LX4/a; */
    public Object f;
    public String g;

    /** <init>(ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "appGroups";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "apps";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "privacyUrl";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.B$f) self).a = arg1;
        ((api.I2.B$f) self).b = arg2;
        ((api.I2.B$f) self).c = arg3;
        ((api.I2.B$f) self).d = arg4;
        ((api.I2.B$f) self).e = arg5;
        ((api.I2.B$f) self).f = arg6;
        ((api.I2.B$f) self).g = arg7;
        return;
    }

    /** b(LI2/B$f;ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;ILjava/lang/Object;)LI2/B$f; */
    public static Object b(Object arg1, int arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, oA4 = null, oA5 = null, oA8 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0, iA6 = 0, iA7 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg9 & 1;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.B$f) arg1).a;
                case 2:
                    iA9 = arg9 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I2.B$f) arg1).b;
                case 4:
                    arg10 = arg3;
                    iA2 = arg9 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I2.B$f) arg1).c;
                case 6:
                    o0 = arg4;
                    iA2 = arg9 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I2.B$f) arg1).d;
                case 8:
                    i1 = arg5;
                    iA2 = arg9 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I2.B$f) arg1).e;
                case 10:
                    i2 = arg6;
                    iA2 = arg9 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I2.B$f) arg1).f;
                case 12:
                    o3 = arg7;
                    iA2 = arg9 & 64;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg8 = ((api.I2.B$f) arg1).g;
                case 14:
                    o4 = arg8;
                    arg3 = arg1;
                    iA3 = arg2;
                    oA4 = arg10;
                    oA5 = o0;
                    iA6 = i1;
                    iA7 = i2;
                    oA8 = o3;
                    arg10 = o4;
                    arg1 = ((api.I2.B$f) arg3).a(iA3, oA4, oA5, iA6, iA7, oA8, arg10);
                    return arg1;
            }
        }
    }

    /** a(ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;)LI2/B$f; */
    public static Object a(Object self, int arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "appGroups";
        o3 = arg2;
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "apps";
        o4 = arg3;
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "colorStrategy";
        o7 = arg6;
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "privacyUrl";
        o8 = arg7;
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = api.I2.B$f.$allocate();
        o1 = o0;
        i2 = arg1;
        i5 = arg4;
        i6 = arg5;
        ((api.I2.B$f) o1).$init(i2, o3, o4, i5, i6, o7, o8);
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B$f) self).b;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B$f) self).c;
        return o0;
    }

    /** e()LX4/a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B$f) self).f;
        return o0;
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
                    i1 = (arg1 instanceof api.I2.B$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.B$f.class);
                    i1 = ((api.I2.B$f) self).a;
                    i3 = ((api.I2.B$f) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.B$f) self).b;
                    o3 = ((api.I2.B$f) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.B$f) self).c;
                    o3 = ((api.I2.B$f) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.B$f) self).d;
                    i3 = ((api.I2.B$f) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.B$f) self).e;
                    i3 = ((api.I2.B$f) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I2.B$f) self).f;
                    o3 = ((api.I2.B$f) arg1).f;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.I2.B$f) self).g;
                    arg1 = ((api.I2.B$f) arg1).g;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.B$f) self).a;
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.B$f) self).d;
        return i0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B$f) self).g;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.I2.B$f) self).a;
        i0 = api.java.lang.Boolean.$hashCode(i0);
        i0 = i0 * 31;
        o1 = ((api.I2.B$f) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.B$f) self).c;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.B$f) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.B$f) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.B$f) self).f;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.B$f) self).g;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.B$f) self).e;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        i0 = ((api.I2.B$f) self).a;
        o1 = ((api.I2.B$f) self).b;
        o2 = ((api.I2.B$f) self).c;
        i3 = ((api.I2.B$f) self).d;
        i4 = ((api.I2.B$f) self).e;
        o5 = ((api.I2.B$f) self).f;
        o6 = ((api.I2.B$f) self).g;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "Configuration(customFirewallRulesEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(i0);
        o0 = ", appGroups=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", apps=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", firewallProtectionEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i3);
        o0 = ", usageAccessGiven=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i4);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
