package lowered.I2;

/** I2.I$c */
public final class I$c {
    public boolean a;
    public boolean b;
    /** Ljava/util/List; */
    public Object c;
    /** LI2/I$a; */
    public Object d;
    /** LI2/I$e; */
    public Object e;
    public boolean f;
    public String g;

    /** <init>(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "installationSteps";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsNavigationType";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "certificateLabelId";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.I$c) self).a = arg1;
        ((api.I2.I$c) self).b = arg2;
        ((api.I2.I$c) self).c = arg3;
        ((api.I2.I$c) self).d = arg4;
        ((api.I2.I$c) self).e = arg5;
        ((api.I2.I$c) self).f = arg6;
        ((api.I2.I$c) self).g = arg7;
        return;
    }

    /** b(LI2/I$c;ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;ILjava/lang/Object;)LI2/I$c; */
    public static Object b(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null, oA6 = null;
        int i3 = 0, iA3 = 0, iA4 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg9 & 1;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.I$c) arg1).a;
                case 2:
                    iA9 = arg9 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I2.I$c) arg1).b;
                case 4:
                    iA9 = arg3;
                    arg3 = arg9 & 4;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I2.I$c) arg1).c;
                case 6:
                    o0 = arg4;
                    arg3 = arg9 & 8;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I2.I$c) arg1).d;
                case 8:
                    o1 = arg5;
                    arg3 = arg9 & 16;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I2.I$c) arg1).e;
                case 10:
                    o2 = arg6;
                    arg3 = arg9 & 32;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I2.I$c) arg1).f;
                case 12:
                    i3 = arg7;
                    arg3 = arg9 & 64;
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    arg8 = ((api.I2.I$c) arg1).g;
                case 14:
                    o4 = arg8;
                    oA2 = arg1;
                    iA3 = arg2;
                    iA4 = iA9;
                    arg6 = o0;
                    oA6 = o1;
                    arg8 = o2;
                    arg9 = i3;
                    arg10 = o4;
                    arg1 = ((api.I2.I$c) oA2).a(iA3, iA4, arg6, oA6, arg8, arg9, arg10);
                    return arg1;
            }
        }
    }

    /** a(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)LI2/I$c; */
    public static Object a(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        o0 = "installationSteps";
        o4 = arg3;
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsNavigationType";
        o6 = arg5;
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "certificateLabelId";
        o8 = arg7;
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = api.I2.I$c.$allocate();
        o1 = o0;
        i2 = arg1;
        i3 = arg2;
        o5 = arg4;
        i7 = arg6;
        ((api.I2.I$c) o1).$init(i2, i3, o4, o5, o6, i7, o8);
        return o0;
    }

    /** c()LI2/I$a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.I$c) self).d;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.I$c) self).b;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.I$c) self).a;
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
                    i1 = (arg1 instanceof api.I2.I$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.I$c.class);
                    i1 = ((api.I2.I$c) self).a;
                    i3 = ((api.I2.I$c) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.I$c) self).b;
                    i3 = ((api.I2.I$c) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.I$c) self).c;
                    o3 = ((api.I2.I$c) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.I$c) self).d;
                    o3 = ((api.I2.I$c) arg1).d;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.I$c) self).e;
                    o3 = ((api.I2.I$c) arg1).e;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.I$c) self).f;
                    i3 = ((api.I2.I$c) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.I2.I$c) self).g;
                    arg1 = ((api.I2.I$c) arg1).g;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.I$c) self).g;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.I$c) self).c;
        return o0;
    }

    /** h()LI2/I$e; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.I$c) self).e;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.I$c) self).a;
                    i0 = api.java.lang.Boolean.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.I2.I$c) self).b;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.I$c) self).c;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.I$c) self).d;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.I$c) self).e;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I2.I$c) self).f;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.I$c) self).g;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.I$c) self).f;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        i0 = ((api.I2.I$c) self).a;
        i1 = ((api.I2.I$c) self).b;
        o2 = ((api.I2.I$c) self).c;
        o3 = ((api.I2.I$c) self).d;
        o4 = ((api.I2.I$c) self).e;
        i5 = ((api.I2.I$c) self).f;
        o6 = ((api.I2.I$c) self).g;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "Configuration(certInstalled=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(i0);
        o0 = ", certAndIntermediateCertInstalled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i1);
        o0 = ", installationSteps=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", additionalTooltipType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", settingsNavigationType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", tooltipExpanded=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i5);
        o0 = ", certificateLabelId=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
