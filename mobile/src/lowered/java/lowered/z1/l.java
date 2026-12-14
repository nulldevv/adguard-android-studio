package lowered.z1;

/** z1.l */
public final class l {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/Boolean; */
    public Object k;
    /** Ljava/lang/Boolean; */
    public Object l;
    /** Ljava/lang/Boolean; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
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
        o0 = self;
        ((api.z1.l) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z1.l) self).e = arg1;
        ((api.z1.l) self).i = arg2;
        ((api.z1.l) self).j = arg3;
        ((api.z1.l) self).k = arg4;
        ((api.z1.l) self).l = arg5;
        ((api.z1.l) self).m = arg6;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA7 = null;
        int i0 = 0, iA2 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    iA8 = arg7 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg8 = o0;
                    block = 5; continue;
                case 4:
                    arg8 = arg2;
                case 5:
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    o1 = arg3;
                case 8:
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    o2 = o0;
                    block = 11; continue;
                case 10:
                    o2 = arg4;
                case 11:
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    o3 = o0;
                    block = 14; continue;
                case 13:
                    o3 = arg5;
                case 14:
                    iA2 = arg7 & 32;
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = arg6;
                case 17:
                    arg2 = self;
                    arg3 = arg1;
                    arg4 = arg8;
                    arg5 = o1;
                    arg6 = o2;
                    oA7 = o3;
                    arg8 = o0;
                    ((api.z1.l) arg2).$init(arg3, arg4, arg5, arg6, oA7, arg8);
                    return;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.z1.l) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Lz1/l; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "internetOnCellularIsAllowed";
                    o3 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
                    o4 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnWiFiIsAllowed";
                    o5 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
                    o6 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetRoamingState";
                    o7 = ((api.c4.a) arg1).g(o0);
                    o0 = "packageNames";
                    o1 = api.z1.l$a.e;
                    arg1 = ((api.c4.a) arg1).m(o0, o1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o2 = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = api.f7.q.m();
                    block = 2; continue;
                case 4:
                    arg1 = api.z1.l.$allocate();
                    o1 = arg1;
                    ((api.z1.l) o1).$init(o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** c()Ljava/lang/Boolean; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).i;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).j;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.z1.l ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.z1.l) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.z1.l.class);
                    o3 = ((api.z1.l) arg1).e;
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    if (o1 == null) { block = 28; continue; }
                case 8:
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    i4 = ((api.java.util.Collection) o1).size();
                    i5 = ((api.java.util.Collection) o3).size();
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    block = 28; continue;
                case 12:
                    o1 = api.f7.q.b1(o1);
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o1).contains(o4);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    block = 28; continue;
                case 16:
                    ((api.java.util.List) o1).remove(o4);
                    block = 13; continue;
                case 17:
                    o1 = ((api.z1.l) self).i;
                    o3 = ((api.z1.l) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    o1 = ((api.z1.l) self).j;
                    o3 = ((api.z1.l) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = ((api.z1.l) self).k;
                    o3 = ((api.z1.l) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    o1 = ((api.z1.l) self).l;
                    o3 = ((api.z1.l) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    return i2;
                case 25:
                    o1 = ((api.z1.l) self).m;
                    arg1 = ((api.z1.l) arg1).m;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    return i0;
                case 28:
                    return i2;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).l;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).m;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.l) self).e;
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
                    o0 = ((api.z1.l) self).e;
                    o0 = api.f7.q.d1(o0);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.z1.l) self).i;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.l) self).j;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.l) self).k;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.l) self).l;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.l) self).m;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 14:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.z1.l) self).i = arg1;
        return;
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.z1.l) self).j = arg1;
        return;
    }

    /** k(Ljava/lang/Boolean;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.z1.l) self).k = arg1;
        return;
    }

    /** l(Ljava/lang/Boolean;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.z1.l) self).l = arg1;
        return;
    }

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.z1.l) self).m = arg1;
        return;
    }

    /** n(Ljava/util/List;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.z1.l) self).e = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.z1.l) self).e;
        o1 = api.z1.l$b.e;
        o2 = "packageNames";
        ((api.c4.b) arg1).h(o2, o0, o1);
        o0 = "internetOnCellularIsAllowed";
        o1 = ((api.z1.l) self).i;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
        o1 = ((api.z1.l) self).j;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnWiFiIsAllowed";
        o1 = ((api.z1.l) self).k;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
        o1 = ((api.z1.l) self).l;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetRoamingState";
        o1 = ((api.z1.l) self).m;
        ((api.c4.b) arg1).o(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.z1.l) self).e;
        o1 = ((api.z1.l) self).i;
        o2 = ((api.z1.l) self).j;
        o3 = ((api.z1.l) self).k;
        o4 = ((api.z1.l) self).l;
        o5 = ((api.z1.l) self).m;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "PersistentCustomFirewallRuleBundle(packageNames=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", internetOnCellularIsAllowed=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", internetOnCellularIsAllowedWhenScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", internetOnWiFiIsAllowed=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", internetOnWiFiIsAllowedWhenScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", internetRoamingState=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
