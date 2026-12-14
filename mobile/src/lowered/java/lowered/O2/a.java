package lowered.O2;

/** O2.a */
public final class a {
    /** LL/a; */
    public Object a;
    public boolean b;
    public boolean c;
    /** Ljava/lang/Integer; */
    public Object d;
    /** Ljava/lang/Integer; */
    public Object e;
    public boolean f;

    /** <init>(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "category";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.a) self).a = arg1;
        ((api.O2.a) self).b = arg2;
        ((api.O2.a) self).c = arg3;
        ((api.O2.a) self).d = arg4;
        ((api.O2.a) self).e = arg5;
        ((api.O2.a) self).f = arg6;
        return;
    }

    /** b(LO2/a;LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;ZILjava/lang/Object;)LO2/a; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, oA2 = null, oA3 = null, oA6 = null, oA7 = null;
        int i0 = 0, i3 = 0, iA4 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.O2.a) arg1).a;
                case 2:
                    iA8 = arg8 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.O2.a) arg1).b;
                case 4:
                    iA8 = arg3;
                    arg3 = arg8 & 4;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.O2.a) arg1).c;
                case 6:
                    i0 = arg4;
                    arg3 = arg8 & 8;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.O2.a) arg1).d;
                case 8:
                    o1 = arg5;
                    arg3 = arg8 & 16;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.O2.a) arg1).e;
                case 10:
                    o2 = arg6;
                    arg3 = arg8 & 32;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.O2.a) arg1).f;
                case 12:
                    i3 = arg7;
                    oA2 = arg1;
                    oA3 = arg2;
                    iA4 = iA8;
                    iA5 = i0;
                    oA6 = o1;
                    oA7 = o2;
                    iA8 = i3;
                    arg1 = ((api.O2.a) oA2).a(oA3, iA4, iA5, oA6, oA7, iA8);
                    return arg1;
            }
        }
    }

    /** a(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)LO2/a; */
    public static Object a(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i7 = 0;
        o0 = "category";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.O2.a.$allocate();
        o1 = o0;
        o2 = arg1;
        i3 = arg2;
        i4 = arg3;
        o5 = arg4;
        o6 = arg5;
        i7 = arg6;
        ((api.O2.a) o1).$init(o2, i3, i4, o5, o6, i7);
        return o0;
    }

    /** c()LL/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.a) self).a;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.a) self).b;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.a) self).f;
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
                    i1 = (arg1 instanceof api.O2.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a.class);
                    o1 = ((api.O2.a) self).a;
                    o3 = ((api.O2.a) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.O2.a) self).b;
                    i3 = ((api.O2.a) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.O2.a) self).c;
                    i3 = ((api.O2.a) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.O2.a) self).d;
                    o3 = ((api.O2.a) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.O2.a) self).e;
                    o3 = ((api.O2.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.O2.a) self).f;
                    iA1 = ((api.O2.a) arg1).f;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.a) self).c;
        return i0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.a) self).d;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.a) self).e;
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
                    o0 = ((api.O2.a) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    i1 = ((api.O2.a) self).b;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.O2.a) self).c;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.O2.a) self).d;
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
                    o1 = ((api.O2.a) self).e;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.O2.a) self).f;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.O2.a) self).a;
        i1 = ((api.O2.a) self).b;
        i2 = ((api.O2.a) self).c;
        o3 = ((api.O2.a) self).d;
        o4 = ((api.O2.a) self).e;
        i5 = ((api.O2.a) self).f;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "CategoryItem(category=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", checked=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i1);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i2);
        o0 = ", extensionsCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", firewallRulesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", dependsOnFiltersCategory=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
