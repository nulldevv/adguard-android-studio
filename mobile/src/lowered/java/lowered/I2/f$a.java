package lowered.I2;

/** I2.f$a */
public final class f$a {
    /** LT2/k; */
    public Object a;
    /** LC5/a; */
    public Object b;
    /** LT2/j; */
    public Object c;
    /** Ljava/util/Set; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** LI2/f$b; */
    public Object g;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        i8 = 127;
        i9 = 0;
        o9 = null;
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
        o0 = self;
        ((api.I2.f$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "ruleTextHolder";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "allowedModifiers";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "templates";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "modifiers";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.f$a) self).a = arg1;
        ((api.I2.f$a) self).b = arg2;
        ((api.I2.f$a) self).c = arg3;
        ((api.I2.f$a) self).d = arg4;
        ((api.I2.f$a) self).e = arg5;
        ((api.I2.f$a) self).f = arg6;
        ((api.I2.f$a) self).g = arg7;
        return;
    }

    /** <init>(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA8 = null;
        int i0 = 0, iA1 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg8 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg9 = o0;
                    block = 3; continue;
                case 2:
                    arg9 = arg1;
                case 3:
                    iA1 = arg8 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.C5.a.$allocate();
                    arg1 = "";
                    ((api.C5.a) arg2).$init(arg1);
                case 5:
                    o1 = arg2;
                    iA1 = arg8 & 4;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o2 = o0;
                    block = 8; continue;
                case 7:
                    o2 = arg3;
                case 8:
                    iA1 = arg8 & 8;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg4 = api.f7.V.d();
                case 10:
                    o3 = arg4;
                    iA1 = arg8 & 16;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg5 = api.f7.q.m();
                case 12:
                    o4 = arg5;
                    iA1 = arg8 & 32;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg6 = api.f7.q.m();
                case 14:
                    o5 = arg6;
                    iA1 = arg8 & 64;
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    oA8 = o0;
                    block = 17; continue;
                case 16:
                    oA8 = arg7;
                case 17:
                    arg1 = self;
                    arg2 = arg9;
                    arg3 = o1;
                    arg4 = o2;
                    arg5 = o3;
                    arg6 = o4;
                    arg7 = o5;
                    ((api.I2.f$a) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, oA8);
                    return;
            }
        }
    }

    /** b(LI2/f$a;LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILjava/lang/Object;)LI2/f$a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA8 = null;
        int iA2 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg9 & 1;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.f$a) arg1).a;
                case 2:
                    iA9 = arg9 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I2.f$a) arg1).b;
                case 4:
                    arg10 = arg3;
                    iA2 = arg9 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I2.f$a) arg1).c;
                case 6:
                    o0 = arg4;
                    iA2 = arg9 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I2.f$a) arg1).d;
                case 8:
                    o1 = arg5;
                    iA2 = arg9 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I2.f$a) arg1).e;
                case 10:
                    o2 = arg6;
                    iA2 = arg9 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I2.f$a) arg1).f;
                case 12:
                    o3 = arg7;
                    iA2 = arg9 & 64;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg8 = ((api.I2.f$a) arg1).g;
                case 14:
                    o4 = arg8;
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = arg10;
                    arg6 = o0;
                    arg7 = o1;
                    arg8 = o2;
                    oA8 = o3;
                    arg10 = o4;
                    arg1 = ((api.I2.f$a) arg3).a(arg4, arg5, arg6, arg7, arg8, oA8, arg10);
                    return arg1;
            }
        }
    }

    /** a(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)LI2/f$a; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "ruleTextHolder";
        o3 = arg2;
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "allowedModifiers";
        o5 = arg4;
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "templates";
        o6 = arg5;
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "modifiers";
        o7 = arg6;
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = api.I2.f$a.$allocate();
        o1 = o0;
        o2 = arg1;
        o4 = arg3;
        o8 = arg7;
        ((api.I2.f$a) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).d;
        return o0;
    }

    /** d()LI2/f$b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).g;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).f;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.f$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.f$a.class);
                    o1 = ((api.I2.f$a) self).a;
                    o3 = ((api.I2.f$a) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.f$a) self).b;
                    o3 = ((api.I2.f$a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.f$a) self).c;
                    o3 = ((api.I2.f$a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.f$a) self).d;
                    o3 = ((api.I2.f$a) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.f$a) self).e;
                    o3 = ((api.I2.f$a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I2.f$a) self).f;
                    o3 = ((api.I2.f$a) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.I2.f$a) self).g;
                    arg1 = ((api.I2.f$a) arg1).g;
                    if (o1 == arg1) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()LC5/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).b;
        return o0;
    }

    /** g()LT2/k; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).a;
        return o0;
    }

    /** h()LT2/j; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).c;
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
                    o0 = ((api.I2.f$a) self).a;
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
                    o2 = ((api.I2.f$a) self).b;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.f$a) self).c;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.f$a) self).d;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.f$a) self).e;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.f$a) self).f;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.f$a) self).g;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f$a) self).e;
        return o0;
    }

    /** j(Ljava/util/Set;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I2.f$a) self).d = arg1;
        return;
    }

    /** k(LI2/f$b;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.I2.f$a) self).g = arg1;
        return;
    }

    /** l(Ljava/util/List;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I2.f$a) self).f = arg1;
        return;
    }

    /** m(LC5/a;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I2.f$a) self).b = arg1;
        return;
    }

    /** n(LT2/k;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.I2.f$a) self).a = arg1;
        return;
    }

    /** o(LT2/j;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.I2.f$a) self).c = arg1;
        return;
    }

    /** p(Ljava/util/List;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I2.f$a) self).e = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.I2.f$a) self).a;
        o1 = ((api.I2.f$a) self).b;
        o2 = ((api.I2.f$a) self).c;
        o3 = ((api.I2.f$a) self).d;
        o4 = ((api.I2.f$a) self).e;
        o5 = ((api.I2.f$a) self).f;
        o6 = ((api.I2.f$a) self).g;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "Configuration(ruleType=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", ruleTextHolder=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", selectedTemplate=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", allowedModifiers=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", templates=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", modifiers=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", errorType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
