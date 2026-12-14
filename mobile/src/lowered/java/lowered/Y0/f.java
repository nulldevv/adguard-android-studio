package lowered.Y0;

/** Y0.f */
public final class f {
    /** LY0/f$b; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** LE1/P; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** LY0/d; */
    public Object e;
    /** Lm3/L; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y0.f$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Y0.f$b) o0).$init(o1);
        api.Y0.f.g = o0;
        o0 = api.C3.q.a;
        o1 = api.Y0.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.Y0.f.h = o0;
        return;
    }

    /** <init>(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Y0.f) self).c = arg1;
        ((api.Y0.f) self).d = arg2;
        ((api.Y0.f) self).e = arg3;
        arg1 = "protection-settings-manager-initialization";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.Y0.f) self).f = arg1;
        arg2 = api.Y0.f$a.$allocate();
        ((api.Y0.f$a) arg2).$init(self, arg4);
        ((api.m3.P) arg1).d(arg2);
        return;
    }

    /** D(LY0/f;Le4/b;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.Y0.f) arg1).N6(arg2);
        return;
    }

    /** N6(Le4/b;)V */
    public static void N6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e4.b) arg1).a();
                    i1 = (o0 instanceof api.z1.p ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.z1.p.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.Y0.f.h;
                    arg1 = ((api.e4.b) arg1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown storage key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return;
                case 5:
                    arg1 = api.Y0.f$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) arg1)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 6:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 7:
                    i0 = 3;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.Y0.f) self).zb();
                case 10:
                    return;
            }
        }
    }

    /** R0(LY0/f;)V */
    public static void R0(Object arg1) throws Throwable {
        ((api.Y0.f) arg1).zb();
        return;
    }

    /** o7(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z */
    public static int o7(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** z()LC3/n; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.Y0.f.h;
        return o0;
    }

    /** A5(LY0/f$c;)Ljava/lang/String; */
    public static Object A5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y0.f$d.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = "/preset/routes_equipment/ipv4_routes_exclusions.txt";
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt";
                    block = 7; continue;
                case 6:
                    arg1 = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt";
                case 7:
                    return arg1;
            }
        }
    }

    /** Ab(Ljava/lang/Long;)V */
    public static void Ab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Y0.f) self).e;
                    l1 = ((api.Y0.d) arg1).j();
                    arg1 = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.P) o0).B3(arg1);
                    return;
            }
        }
    }

    /** Ba()V */
    public static void Ba(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).K3(o1);
        return;
    }

    /** Bb(Ljava/lang/Long;)V */
    public static void Bb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Y0.f) self).e;
                    l1 = ((api.Y0.d) arg1).a();
                    arg1 = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.P) o0).C3(arg1);
                    return;
            }
        }
    }

    /** C7(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int C7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.N8.o.c1(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.x3.w.b(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    i9 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.N8.o.y(o3);
                    i3 = i3 ^ i9;
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 != 0) { block = 8; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 11:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "\n";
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
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return i9;
            }
        }
    }

    /** Cb(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode; */
    public static Object Cb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.c.a;
                    o0 = ((api.I5.c) o0).f();
                    o1 = api.I5.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    o2 = api.k3.a.a;
                    i2 = ((api.k3.a) o2).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.Y0.f$d.b;
                    i3 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i3];
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 3;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    arg1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    block = 9; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                case 9:
                    return arg1;
            }
        }
    }

    /** F1()Z */
    public static int F1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).F1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** F7()V */
    public static void F7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).y3(o1);
        return;
    }

    /** G9(Z)V */
    public static void G9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).z3(oA1);
        return;
    }

    /** I6(Z)V */
    public static void I6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).H3(oA1);
        return;
    }

    /** K0()I */
    public static int K0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).K0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** K1()Le0/a; */
    public static Object K1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l11 = 0L, l12 = 0L;
        o17 = api.e0.a.$allocate();
        o0 = o17;
        o1 = ((api.Y0.f) self).x();
        i2 = ((api.Y0.f) self).Q1();
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.Y0.f) self).T1();
        o3 = api.java.lang.Boolean.valueOf(i3);
        o4 = ((api.Y0.f) self).L1();
        o5 = ((api.Y0.f) self).s1();
        o6 = ((api.Y0.f) self).v0();
        i7 = ((api.Y0.f) self).F1();
        o7 = api.java.lang.Boolean.valueOf(i7);
        i8 = ((api.Y0.f) self).u0();
        o8 = api.java.lang.Boolean.valueOf(i8);
        i9 = ((api.Y0.f) self).y0();
        o9 = api.java.lang.Integer.valueOf(i9);
        o10 = ((api.Y0.f) self).w3();
        l11 = ((api.Y0.f) self).h3();
        o11 = api.java.lang.Long.valueOf(l11);
        l12 = ((api.Y0.f) self).h1();
        o12 = api.java.lang.Long.valueOf(l12);
        o13 = ((api.Y0.f) self).X();
        i14 = ((api.Y0.f) self).O();
        o14 = api.java.lang.Boolean.valueOf(i14);
        i15 = ((api.Y0.f) self).K0();
        o15 = api.java.lang.Integer.valueOf(i15);
        i16 = ((api.Y0.f) self).V();
        o16 = api.java.lang.Integer.valueOf(i16);
        ((api.e0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }

    /** L1()Ljava/lang/String; */
    public static Object L1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).L1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).O2();
                case 2:
                    return o0;
            }
        }
    }

    /** La()V */
    public static void La(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).w0(o1);
        return;
    }

    /** N9(Z)V */
    public static void N9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).A3(oA1);
        return;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).O();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).f();
                case 3:
                    return i0;
            }
        }
    }

    /** O2()Ljava/lang/String; */
    public static Object O2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = "/preset/pkg_exclusions.txt";
                    o0 = ((api.x5.b) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** O4()V */
    public static void O4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).z3(o1);
        return;
    }

    /** O7()V */
    public static void O7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).I3(o1);
        return;
    }

    /** Q1()Z */
    public static int Q1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).Q1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).i();
                case 3:
                    return i0;
            }
        }
    }

    /** Q9()V */
    public static void Q9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).B3(o1);
        return;
    }

    /** R2()LY0/c$b; */
    public static Object R2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o9 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o9 = api.Y0.c$b.$allocate();
        i1 = ((api.Y0.f) self).y0();
        o2 = ((api.Y0.f) self).w3();
        i3 = ((api.Y0.f) self).F1();
        o0 = ((api.Y0.f) self).s1();
        o4 = api.x3.e.c(o0);
        o0 = ((api.Y0.f) self).v0();
        o5 = api.x3.e.c(o0);
        i6 = ((api.Y0.f) self).O();
        i7 = ((api.Y0.f) self).K0();
        i8 = ((api.Y0.f) self).V();
        o0 = o9;
        ((api.Y0.c$b) o0).$init(i1, o2, i3, o4, o5, i6, i7, i8);
        return o9;
    }

    /** Ra()V */
    public static void Ra(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).F3(o1);
        return;
    }

    /** S2()Ljava/lang/String; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = "/preset/quic_pkg_exclusions.txt";
                    o0 = ((api.x5.b) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** S9()V */
    public static void S9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).C3(o1);
        return;
    }

    /** T1()Z */
    public static int T1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).T1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).h();
                case 3:
                    return i0;
            }
        }
    }

    /** T3(Z)V */
    public static void T3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).I3(oA1);
        return;
    }

    /** T9(Ljava/lang/String;)V */
    public static void T9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Y0.f) self).c;
        ((api.E1.P) o0).G3(arg1);
        return;
    }

    /** U0(Le0/a;)V */
    public static void U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.e0.a) arg1).g();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.Y0.f) self).x();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.Y0.f) self).wb(o0);
                case 3:
                    o0 = ((api.e0.a) arg1).k();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.f) self).Q1();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.Y0.f) self).m8(i0);
                case 6:
                    o0 = ((api.e0.a) arg1).m();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.f) self).T1();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.Y0.f) self).N9(i0);
                case 9:
                    o0 = ((api.e0.a) arg1).e();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.Y0.f) self).L1();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    ((api.Y0.f) self).b2(o0);
                case 12:
                    o0 = ((api.e0.a) arg1).h();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.f) self).y0();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.Y0.f) self).v4(i0);
                case 15:
                    o0 = ((api.e0.a) arg1).l();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o0 = ((api.Y0.f) self).Cb(o0);
                    o1 = ((api.Y0.f) self).w3();
                    if (o1 == o0) { block = 18; continue; }
                case 17:
                    ((api.Y0.f) self).b3(o0);
                case 18:
                    o0 = ((api.e0.a) arg1).q();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.Y0.f) self).h3();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.Y0.f) self).Ab(o0);
                case 21:
                    o0 = ((api.e0.a) arg1).r();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.Y0.f) self).h1();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.Y0.f) self).Bb(o0);
                case 24:
                    o0 = ((api.e0.a) arg1).i();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.Y0.f) self).X();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.Y0.f) self).w0(o0);
                case 27:
                    o0 = ((api.e0.a) arg1).c();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.Y0.f) self).s1();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.Y0.f) self).T9(o0);
                case 30:
                    o0 = ((api.e0.a) arg1).d();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.Y0.f) self).v0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.Y0.f) self).fa(o0);
                case 33:
                    o0 = ((api.e0.a) arg1).f();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.f) self).F1();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.Y0.f) self).G9(i0);
                case 36:
                    o0 = ((api.e0.a) arg1).j();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.f) self).u0();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.Y0.f) self).ra(i0);
                case 39:
                    o0 = ((api.e0.a) arg1).o();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.f) self).O();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.Y0.f) self).T3(i0);
                case 42:
                    o0 = ((api.e0.a) arg1).n();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.f) self).K0();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.Y0.f) self).xb(i0);
                case 45:
                    arg1 = ((api.e0.a) arg1).p();
                    if (arg1 == null) { block = 48; continue; }
                case 46:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    i0 = ((api.Y0.f) self).V();
                    if (i0 == iA1) { block = 48; continue; }
                case 47:
                    ((api.Y0.f) self).yb(iA1);
                case 48:
                    return;
            }
        }
    }

    /** U9()V */
    public static void U9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).D3(o1);
        return;
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).V();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** X()Ljava/lang/String; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).X();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).S2();
                case 2:
                    return o0;
            }
        }
    }

    /** X8()V */
    public static void X8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).x3(o1);
        return;
    }

    /** Y8(Ljava/util/List;)LY0/a; */
    public static Object Y8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.x3.v.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = "..";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.N8.o.D0(o2, o3, i4, i5, i6, o7);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.N8.o.m(o3);
                    if (o3 == null) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 10:
                    i1 = ((api.java.util.List) o2).size();
                    i3 = 2;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    arg1 = api.Y0.a.IncorrectSyntax;
                    return arg1;
                case 12:
                    i1 = ((api.java.util.Collection) o2).isEmpty();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    if (i3 < 0) { block = 18; continue; }
                case 17:
                    i4 = 65535;
                    if (i3 <= i4) { block = 15; continue; }
                case 18:
                    arg1 = api.Y0.a.ValueOutOfRange;
                    return arg1;
                case 19:
                    i1 = 0;
                    o1 = null;
                    o3 = ((api.java.util.List) o2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i4 = 1;
                    o5 = ((api.java.util.List) o2).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    if (i3 < i5) { block = 21; continue; }
                case 20:
                    arg1 = api.Y0.a.FirstPortGreater;
                    return arg1;
                case 21:
                    o3 = api.z1.o.$allocate();
                    o1 = ((api.java.util.List) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o2 = ((api.java.util.List) o2).get(i4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.z1.o) o3).$init(i1, i2);
                    ((api.java.util.Collection) arg1).add(o3);
                    block = 5; continue;
                case 22:
                    ((api.Y0.f) self).wb(arg1);
                    arg1 = api.Y0.a.Written;
                    return arg1;
            }
        }
    }

    /** Ya()V */
    public static void Ya(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).b3(o1);
        return;
    }

    /** b2(Ljava/lang/String;)V */
    public static void b2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Y0.f) self).c;
        ((api.E1.P) o0).b2(arg1);
        return;
    }

    /** b3(Lcom/adguard/android/storage/RoutingMode;)V */
    public static void b3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Y0.f) self).c;
        ((api.E1.P) o0).b3(arg1);
        return;
    }

    /** b8(Ljava/util/List;)Z */
    public static int b8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.Y0.f$e.e;
        o1 = api.Y0.f$f.$allocate();
        ((api.Y0.f$f) o1).$init(self);
        iA1 = ((api.Y0.f) self).C7(arg1, o0, o1);
        return iA1;
    }

    /** c2()Ljava/lang/String; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = ((api.Y0.f) self).e;
                    o1 = ((api.Y0.d) o1).k();
                    o1 = ((api.Y0.f) self).A5(o1);
                    o0 = ((api.x5.b) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** c7(I)Z */
    public static int c7(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.f$j.$allocate();
        ((api.Y0.f$j) o0).$init(self);
        arg1 = ((api.Y0.f) self).s6(arg1, o0);
        return arg1;
    }

    /** d0()Z */
    public static int d0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).d0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** d4()V */
    public static void d4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).G3(o1);
        return;
    }

    /** e2()Ljava/lang/String; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = "/preset/routes_equipment/ipv6_routes_exclusions.txt";
                    o0 = ((api.x5.b) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** f2()Ljava/lang/String; */
    public static Object f2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.f) self).c;
        o0 = ((api.E1.P) o0).f2();
        return o0;
    }

    /** fa(Ljava/lang/String;)V */
    public static void fa(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Y0.f) self).c;
        ((api.E1.P) o0).F3(arg1);
        return;
    }

    /** fb(Ljava/lang/Long;)Z */
    public static int fb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Y0.f$n.$allocate();
        ((api.Y0.f$n) o0).$init(self);
        iA1 = ((api.Y0.f) self).o7(arg1, o0);
        return iA1;
    }

    /** h1()J */
    public static long h1(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).h1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    l0 = ((api.Y0.d) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** h3()J */
    public static long h3(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).h3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    l0 = ((api.Y0.d) o0).j();
                case 3:
                    return l0;
            }
        }
    }

    /** i9()V */
    public static void i9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).A3(o1);
        return;
    }

    /** m8(Z)V */
    public static void m8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).E3(oA1);
        return;
    }

    /** ma(LY0/b;)V */
    public static void ma(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protectionSettingsFromLink";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Y0.b) arg1).a();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.f) self).y0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.Y0.f) self).v4(i0);
                case 3:
                    arg1 = ((api.Y0.b) arg1).b();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.Y0.f) self).Cb(arg1);
                    o0 = ((api.Y0.f) self).w3();
                    if (o0 == arg1) { block = 6; continue; }
                case 5:
                    ((api.Y0.f) self).b3(arg1);
                case 6:
                    return;
            }
        }
    }

    /** na(Ljava/util/List;)Z */
    public static int na(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.Y0.f$g.e;
        o1 = api.Y0.f$h.$allocate();
        ((api.Y0.f$h) o1).$init(self);
        iA1 = ((api.Y0.f) self).C7(arg1, o0, o1);
        return iA1;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.e0.a.class);
        ((api.Y0.f) self).U0(arg1);
        return;
    }

    /** q7(I)Z */
    public static int q7(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.f$i.$allocate();
        ((api.Y0.f$i) o0).$init(self);
        arg1 = ((api.Y0.f) self).s6(arg1, o0);
        return arg1;
    }

    /** q8(Ljava/lang/Long;)Z */
    public static int q8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Y0.f$m.$allocate();
        ((api.Y0.f$m) o0).$init(self);
        iA1 = ((api.Y0.f) self).o7(arg1, o0);
        return iA1;
    }

    /** ra(Z)V */
    public static void ra(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.P) o0).x3(oA1);
        return;
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.Y0.c$a.a(self);
        return i0;
    }

    /** s1()Ljava/lang/String; */
    public static Object s1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).s1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).c2();
                case 2:
                    return o0;
            }
        }
    }

    /** s6(ILkotlin/jvm/functions/Function1;)Z */
    public static int s6(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(oA1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.f) self).K1();
        return o0;
    }

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).u0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** v0()Ljava/lang/String; */
    public static Object v0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).v0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).e2();
                case 2:
                    return o0;
            }
        }
    }

    /** v4(I)V */
    public static void v4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.P) o0).K3(oA1);
        return;
    }

    /** w0(Ljava/lang/String;)V */
    public static void w0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Y0.f) self).c;
        ((api.E1.P) o0).w0(arg1);
        return;
    }

    /** w3()Lcom/adguard/android/storage/RoutingMode; */
    public static Object w3(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).w3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).e;
                    o0 = ((api.Y0.d) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** w6()V */
    public static void w6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).b2(o1);
        return;
    }

    /** wb(Ljava/util/List;)V */
    public static void wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Y0.f) self).c;
                    i1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Y0.f) self).e;
                    arg1 = ((api.Y0.d) arg1).c();
                case 2:
                    ((api.E1.P) o0).J3(arg1);
                    return;
            }
        }
    }

    /** x()Ljava/util/List; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).x();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.f) self).e;
                    o0 = ((api.Y0.d) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** x8()V */
    public static void x8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).J3(o1);
        return;
    }

    /** xb(I)V */
    public static void xb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.P) o0).D3(oA1);
        return;
    }

    /** y0()I */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.f) self).c;
                    o0 = ((api.E1.P) o0).y0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.f) self).e;
                    i0 = ((api.Y0.d) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** y5()V */
    public static void y5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.f) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.P) o0).E3(o1);
        return;
    }

    /** yb(I)V */
    public static void yb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.f) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.P) o0).y3(oA1);
        return;
    }

    /** zb()V */
    public static void zb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT;
                    i1 = ((api.Y0.f) self).Q1();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.SCRIPTLETS_DEBUG;
                    i3 = ((api.Y0.f) self).T1();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o3 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.CONTENTSCRIPT_DEBUG;
                    i4 = ((api.Y0.f) self).T1();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o4 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.PAGE_DEBUG_COMMENTS;
                    o5 = ((api.Y0.f) self).d;
                    o5 = ((api.a1.a) o5).l1();
                    o6 = api.com.adguard.android.storage.LogLevel.Debug;
                    if (o5 != o6) { block = 11; continue; }
                case 10:
                    o2 = o4;
                case 11:
                    o0 = new api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag[] {(api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o0, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o1, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o3, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o2};
                    o0 = api.f7.q.r(o0);
                    o1 = "Flag name";
                    o2 = "Flag value";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.f7.q.p(o1);
                    o2 = api.Y0.f$k.$allocate();
                    o3 = api.Y0.f.h;
                    ((api.Y0.f$k) o2).$init(o3);
                    o3 = api.Y0.f$l.$allocate();
                    ((api.Y0.f$l) o3).$init(o0);
                    api.U3.f.a(o1, o2, o3);
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.class;
                    o1 = api.java.util.EnumSet.noneOf(o1);
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    api.com.adguard.corelibs.CoreLibs.setDeveloperModeFlags(o1);
                    return;
            }
        }
    }
}
