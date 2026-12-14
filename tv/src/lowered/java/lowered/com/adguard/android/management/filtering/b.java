package lowered.com.adguard.android.management.filtering;

/** com.adguard.android.management.filtering.b */
public final class b {
    /** Lcom/adguard/android/management/filtering/b$d; */
    public static Object t;
    /** LF2/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object g;
    /** Lt1/r; */
    public Object h;
    /** Lt1/t; */
    public Object i;
    /** LD/b; */
    public Object j;
    /** Lh/d; */
    public Object k;
    /** LB4/f; */
    public Object l;
    /** Lp2/e; */
    public Object m;
    /** LC/d; */
    public Object n;
    /** LC/f; */
    public Object o;
    /** LT2/a; */
    public Object p;
    /** Lp2/M; */
    public Object q;
    /** Lm6/g; */
    public Object r;
    /** Lp2/K; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.filtering.b$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.filtering.b$d) o0).$init(o1);
        api.com.adguard.android.management.filtering.b.t = o0;
        o0 = api.F2.q.a;
        o1 = api.com.adguard.android.management.filtering.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.com.adguard.android.management.filtering.b.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/r;Lt1/t;LD/b;Lh/d;LB4/f;Lp2/e;LC/d;LC/f;LT2/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "filteringSettingsStorage";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "filtersStorage";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.f(arg10, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg11, o0);
        o0 = "safebrowsing";
        ((api.P2.a) self).$init(o0, arg11);
        ((api.com.adguard.android.management.filtering.b) self).g = arg1;
        ((api.com.adguard.android.management.filtering.b) self).h = arg2;
        ((api.com.adguard.android.management.filtering.b) self).i = arg3;
        ((api.com.adguard.android.management.filtering.b) self).j = arg4;
        ((api.com.adguard.android.management.filtering.b) self).k = arg5;
        ((api.com.adguard.android.management.filtering.b) self).l = arg6;
        ((api.com.adguard.android.management.filtering.b) self).m = arg7;
        ((api.com.adguard.android.management.filtering.b) self).n = arg8;
        ((api.com.adguard.android.management.filtering.b) self).o = arg9;
        ((api.com.adguard.android.management.filtering.b) self).p = arg10;
        ((api.com.adguard.android.management.filtering.b) self).q = arg11;
        arg1 = api.com.adguard.android.management.filtering.b$g.$allocate();
        ((api.com.adguard.android.management.filtering.b$g) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.com.adguard.android.management.filtering.b) self).r = arg1;
        arg1 = "filtering-manager-permissions";
        arg1 = ((api.p2.M) arg11).b(arg1);
        ((api.com.adguard.android.management.filtering.b) self).s = arg1;
        arg1 = api.com.adguard.android.management.filtering.b$a.$allocate();
        ((api.com.adguard.android.management.filtering.b$a) arg1).$init(self);
        arg2 = api.h.d$e.class;
        arg3 = api.kotlin.jvm.internal.G.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg7;
        arg7 = arg1;
        ((api.p2.e) arg2).c(arg3, iA4, iA5, iA6, arg7);
        arg1 = api.com.adguard.android.management.filtering.b.u;
        arg2 = "Filtering manager is initialized";
        ((api.F2.n) arg1).info(arg2);
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.b.u;
        return o0;
    }

    /** V1(Lcom/adguard/android/management/filtering/b;)Lh/d; */
    public static Object V1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).k;
        return arg1;
    }

    /** W1(Lcom/adguard/android/management/filtering/b;)Lp2/e; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).m;
        return arg1;
    }

    /** X1()Lcom/adguard/android/management/filtering/b$d; */
    public static Object X1() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.b.t;
        return o0;
    }

    /** Y1(Lcom/adguard/android/management/filtering/b;)Landroid/content/Context; */
    public static Object Y1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).g;
        return arg1;
    }

    /** Z1(Lcom/adguard/android/management/filtering/b;)LC/d; */
    public static Object Z1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).n;
        return arg1;
    }

    /** a2(Lcom/adguard/android/management/filtering/b;)LC/f; */
    public static Object a2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).o;
        return arg1;
    }

    /** b2(Lcom/adguard/android/management/filtering/b;)LT2/a; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).p;
        return arg1;
    }

    /** c2(Lcom/adguard/android/management/filtering/b;)LB4/f; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).l;
        return arg1;
    }

    /** d2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object d2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).U2(arg2);
        return arg1;
    }

    /** e2(Lcom/adguard/android/management/filtering/b;)LD/b; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).j;
        return arg1;
    }

    /** f2(Lcom/adguard/android/management/filtering/b;)V */
    public static void f2(Object arg1) throws Throwable {
        ((api.com.adguard.android.management.filtering.b) arg1).c3();
        return;
    }

    /** g2(Lcom/adguard/android/management/filtering/b;Lh/d$e;)V */
    public static void g2(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.management.filtering.b) arg1).d3(arg2);
        return;
    }

    /** h2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object h2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).j3(arg2, arg3);
        return arg1;
    }

    /** A2()Ljava/lang/String; */
    public static Object A2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).y();
                case 2:
                    return o0;
            }
        }
    }

    /** B2()Ljava/lang/String; */
    public static Object B2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).z();
                case 2:
                    return o0;
            }
        }
    }

    /** C1(Ljava/lang/String;)V */
    public static void C1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.t1.t) o0).k(arg1);
        return;
    }

    /** C2()Z */
    public static int C2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).L();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).A();
                case 3:
                    return i0;
            }
        }
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        arg1 = api.n6.q.I0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).h3(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** D2()Z */
    public static int D2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).B();
                case 3:
                    return i0;
            }
        }
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).E();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).Y();
                case 3:
                    return i0;
            }
        }
    }

    /** E2()Ljava/util/HashSet; */
    public static Object E2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).u();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.management.filtering.a.b;
                    o1 = ((api.com.adguard.android.management.filtering.a$b) o1).a();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).T2();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Language;
                    ((api.java.util.HashSet) o0).add(o1);
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).q2();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.management.filtering.a.b;
                    o1 = ((api.com.adguard.android.management.filtering.a$b) o1).c();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 6:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.java.util.HashSet) o0).add(o1);
                case 8:
                    return o0;
            }
        }
    }

    /** F0(Z)V */
    public static void F0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.r) o0).I(oA1);
        return;
    }

    /** F2(Z)Ljava/util/List; */
    public static Object F2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h1.d.class);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    o4 = api.com.adguard.android.management.filtering.a.b;
                    o4 = ((api.com.adguard.android.management.filtering.a$b) o4).d();
                    o5 = ((api.h1.d) o3).a();
                    o5 = ((api.h1.a) o5).c();
                    i4 = api.n6.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.com.adguard.android.management.filtering.b) self).E2();
                    o5 = ((api.h1.d) o3).a();
                    o5 = ((api.h1.a) o5).c();
                    i4 = api.n6.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.h1.d) o3).c();
                    i3 = ((api.h1.b) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** G2()Ljava/lang/String; */
    public static Object G2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).v1();
        o6 = "\n";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.V7.o.D0(o0, o1, i2, i3, i4, o5);
        o7 = ((api.com.adguard.android.management.filtering.b) self).r0();
        o8 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i11 = 6;
        i12 = 0;
        o12 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o1 = api.V7.o.D0(o7, o8, i9, i10, i11, o12);
        o1 = api.n6.q.d1(o1);
        o2 = api.n6.q.D0(o0, o1);
        o8 = api.com.adguard.android.management.filtering.b$j.e;
        i9 = 30;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        arg1 = api.n6.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).h3(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** H2()Ljava/lang/String; */
    public static Object H2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
        o1 = ((api.com.adguard.android.management.filtering.b) self).c();
        o1 = api.n6.q.d1(o1);
        o2 = api.n6.q.D0(o0, o1);
        i9 = 62;
        i10 = 0;
        o10 = null;
        o3 = "\n";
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
        o0 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** I2()Lcom/adguard/android/storage/FilteringQuality; */
    public static Object I2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Full;
                case 2:
                    return o0;
            }
        }
    }

    /** J2(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List; */
    public static Object J2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h1.d.class);
                    o3 = ((api.h1.d) o3).a();
                    o3 = ((api.h1.a) o3).c();
                    if (o3 != arg1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).i3(o1);
                    return arg1;
            }
        }
    }

    /** K0(Z)V */
    public static void K0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.t) o0).j(oA1);
        return;
    }

    /** K2()I */
    public static int K2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).E();
                case 3:
                    return i0;
            }
        }
    }

    /** L0(IZ)Lp2/r; */
    public static Object L0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$o.$allocate();
        ((api.com.adguard.android.management.filtering.b$o) o1).$init(self, arg1, arg2);
        oA1 = api.p2.P.a(o0, o1);
        return oA1;
    }

    /** L2()Z */
    public static int L2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).G();
                case 3:
                    return i0;
            }
        }
    }

    /** M2()Z */
    public static int M2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).K();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).H();
                case 3:
                    return i0;
            }
        }
    }

    /** N(Ljava/lang/String;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.t1.t) o0).N(arg1);
        return;
    }

    /** N0(Z)V */
    public static void N0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.r) o0).h(oA1);
        return;
    }

    /** N2()Z */
    public static int N2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).I();
                case 3:
                    return i0;
            }
        }
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.management.filtering.b$l.$allocate();
        ((api.com.adguard.android.management.filtering.b$l) o0).$init(self);
        i1 = 2;
        o1 = new api.B6.a[i1];
        o2 = api.com.adguard.android.management.filtering.b$k.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.q.p(o1);
        return o0;
    }

    /** O2()Z */
    public static int O2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).H();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).J();
                case 3:
                    return i0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).n2();
        return o0;
    }

    /** P2()Z */
    public static int P2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).K();
                case 3:
                    return i0;
            }
        }
    }

    /** Q1(Z)V */
    public static void Q1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.r) o0).s(oA1);
        return;
    }

    /** Q2()Z */
    public static int Q2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).p();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).L();
                case 3:
                    return i0;
            }
        }
    }

    /** R2()I */
    public static int R2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).o();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).M();
                case 3:
                    return i0;
            }
        }
    }

    /** S2()Z */
    public static int S2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).G();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).N();
                case 3:
                    return i0;
            }
        }
    }

    /** T2()Z */
    public static int T2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).O();
                case 3:
                    return i0;
            }
        }
    }

    /** U(Z)V */
    public static void U(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.t) o0).i(oA1);
        return;
    }

    /** U0()Ljava/util/List; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).E2();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h1.d.class);
                    o5 = ((api.h1.d) o4).c();
                    i5 = ((api.h1.b) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.h1.d) o4).a();
                    o5 = ((api.h1.a) o5).c();
                    if (o5 == null) { block = 1; continue; }
                case 4:
                    o4 = ((api.h1.d) o4).a();
                    o4 = ((api.h1.a) o4).c();
                    i4 = api.n6.q.b0(o0, o4);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h1.d.class);
                    i2 = ((api.h1.d) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 7; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** U2(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object U2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Safebrowsing DB update failed";
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$c ? 1 : 0);
                    o1 = " milliseconds later";
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$e$c.class);
                    l2 = ((api.com.adguard.android.management.filtering.a$e$c) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB is up to date and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$e$b.class);
                    l2 = ((api.com.adguard.android.management.filtering.a$e$b) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB has been updated and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V2()Z */
    public static int V2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).t();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).P();
                case 3:
                    return i0;
            }
        }
    }

    /** W2()Z */
    public static int W2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).Q();
                case 3:
                    return i0;
            }
        }
    }

    /** X2()Z */
    public static int X2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).n();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).R();
                case 3:
                    return i0;
            }
        }
    }

    /** Y2()Z */
    public static int Y2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).S();
                case 3:
                    return i0;
            }
        }
    }

    /** Z2()Z */
    public static int Z2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).T();
                case 3:
                    return i0;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** a3()I */
    public static int a3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).w();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).U();
                case 3:
                    return i0;
            }
        }
    }

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o26 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).F2(arg1);
                    o2 = api.n6.q.d1(o0);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).d();
                    o0 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).d();
                    i7 = 0;
                    o7 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o7;
                case 3:
                    o1 = "";
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o4 = o1;
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).g();
                    o0 = ((api.com.adguard.android.management.filtering.b) self).G2();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).g();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o7;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o6 = o1;
                    block = 12; continue;
                case 11:
                    o6 = o0;
                case 12:
                    o13 = api.com.adguard.android.management.filtering.a$d.$allocate();
                    o1 = o13;
                    ((api.com.adguard.android.management.filtering.a$d) o1).$init(o2, i3, o4, i5, o6);
                    o9 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    i0 = ((api.com.adguard.android.management.filtering.b) self).m0();
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    if (arg1 == 0) { block = 16; continue; }
                case 14:
                    i0 = 1;
                case 15:
                    i10 = i0;
                    block = 17; continue;
                case 16:
                    i0 = 0;
                    o0 = null;
                    block = 15; continue;
                case 17:
                    i11 = ((api.com.adguard.android.management.filtering.b) self).E();
                    o0 = api.com.adguard.android.management.filtering.a$c$f.$allocate();
                    o15 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    o16 = ((api.com.adguard.android.management.filtering.b) self).p2();
                    o17 = ((api.com.adguard.android.management.filtering.b) self).l2();
                    o18 = ((api.com.adguard.android.management.filtering.b) self).j2();
                    o19 = ((api.com.adguard.android.management.filtering.b) self).k2();
                    i20 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    i21 = ((api.com.adguard.android.management.filtering.b) self).u2();
                    i22 = ((api.com.adguard.android.management.filtering.b) self).v2();
                    i23 = ((api.com.adguard.android.management.filtering.b) self).D2();
                    i24 = ((api.com.adguard.android.management.filtering.b) self).C2();
                    i25 = ((api.com.adguard.android.management.filtering.b) self).W2();
                    o26 = ((api.com.adguard.android.management.filtering.b) self).o2();
                    i27 = ((api.com.adguard.android.management.filtering.b) self).a3();
                    i28 = ((api.com.adguard.android.management.filtering.b) self).Z2();
                    i29 = ((api.com.adguard.android.management.filtering.b) self).N2();
                    o14 = o0;
                    ((api.com.adguard.android.management.filtering.a$c$f) o14).$init(o15, o16, o17, o18, o19, i20, i21, i22, i23, i24, i25, o26, i27, i28, i29);
                    i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    o12 = o0;
                    block = 21; continue;
                case 20:
                    o12 = o7;
                case 21:
                    o0 = api.com.adguard.android.management.filtering.a$c.$allocate();
                    o8 = o0;
                    ((api.com.adguard.android.management.filtering.a$c) o8).$init(o9, i10, i11, o12, o13);
                    return o0;
            }
        }
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).V();
                case 3:
                    return i0;
            }
        }
    }

    /** b3()I */
    public static int b3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).W();
                case 3:
                    return i0;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).D();
                case 2:
                    return o0;
            }
        }
    }

    /** c3()V */
    public static void c3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).m;
        o1 = api.h3.b.$allocate();
        o2 = api.o1.p.FiltersMeta;
        ((api.h3.b) o1).$init(o2);
        o2 = api.h3.b.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        ((api.p2.e) o0).b(o2, o1);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).X();
                case 3:
                    return i0;
            }
        }
    }

    /** d3(Lh/d$e;)V */
    public static void d3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$m.$allocate();
        ((api.com.adguard.android.management.filtering.b$m) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** e3(Lcom/adguard/android/management/filtering/a$c;)V */
    public static void e3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c) arg1).d();
        o0 = ((api.com.adguard.android.management.filtering.a$d) o0).a();
        o0 = api.n6.q.Z0(o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).s2(o0);
        ((api.com.adguard.android.management.filtering.a$c) arg1).g(o0);
        return;
    }

    /** f3(Ljava/util/List;)V */
    public static void f3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.t1.t) o0).f(arg1);
        return;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** g0()J */
    public static long g0(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).g0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    l0 = ((api.com.adguard.android.management.filtering.b$c) o0).u();
                case 3:
                    return l0;
            }
        }
    }

    /** g3(J)V */
    public static void g3(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.t1.r) o0).d(oA1);
        return;
    }

    /** h1()Ljava/util/Map; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$n.$allocate();
        ((api.com.adguard.android.management.filtering.b$n) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        o0 = ((api.p2.r) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** h3(Ljava/util/List;)V */
    public static void h3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.t1.t) o0).h(arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o0 = ((api.C.d) o0).e();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getId();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.C.e.i(o1);
                    return o0;
            }
        }
    }

    /** i3(Ljava/util/List;)Ljava/util/List; */
    public static Object i3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 3;
        o0 = new api.kotlin.jvm.functions.Function1[i0];
        o1 = api.com.adguard.android.management.filtering.b$p.e;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.b$q.e;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.b$r.e;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o0 = api.q6.a.b(o0);
        arg1 = api.n6.q.S0(arg1, o0);
        return arg1;
    }

    /** j0(Ljava/lang/String;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        o0 = api.n6.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).h3(o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        arg1 = api.n6.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).f3(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j1(Lh1/d;Z)V */
    public static void j1(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.h1.d) arg1).c();
                    i0 = ((api.h1.b) o0).a();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    iA1 = ((api.h1.d) arg1).b();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = api.n6.q.e(arg1);
                    ((api.C.d) o0).b(arg1, arg2);
                    ((api.com.adguard.android.management.filtering.b) self).c3();
                    return;
            }
        }
    }

    /** j2()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object j2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).L2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).L2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).z2();
                    ((api.com.adguard.android.management.filtering.a$c$a) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).L2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).F();
                    ((api.com.adguard.android.management.filtering.a$c$a) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** j3(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object j3(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.management.filtering.a$e$a.a;
                    block = 11; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.a$e$a.a;
                    block = 11; continue;
                case 4:
                    l0 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).timeToNextUpdateSeconds;
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    l4 = 1000L;
                    if (iA2 <= 0) { block = 7; continue; }
                case 5:
                    iA2 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.a$e$b.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.a$e$b) arg1).$init(l0);
                    block = 11; continue;
                case 7:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.adguard.android.management.filtering.a$e$c.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.a$e$c) arg1).$init(l0);
                    block = 11; continue;
                case 10:
                    arg1 = api.com.adguard.android.management.filtering.a$e$c.$allocate();
                    l0 = 3600000L;
                    ((api.com.adguard.android.management.filtering.a$e$c) arg1).$init(l0);
                case 11:
                    return arg1;
            }
        }
    }

    /** k2()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).M2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).M2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).A2();
                    ((api.com.adguard.android.management.filtering.a$c$b) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).M2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).y();
                    ((api.com.adguard.android.management.filtering.a$c$b) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** l2()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).O2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    ((api.com.adguard.android.management.filtering.a$c$c) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).z();
                    ((api.com.adguard.android.management.filtering.a$c$c) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** m0()Z */
    public static int m0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).m0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).t();
                case 3:
                    return i0;
            }
        }
    }

    /** m2()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object m2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).X2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).X2();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).K2();
                    ((api.com.adguard.android.management.filtering.a$c$d) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).X2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i2 = ((api.com.adguard.android.management.filtering.b$c) o2).E();
                    ((api.com.adguard.android.management.filtering.a$c$d) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** n2()LR/c; */
    public static Object n2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null;
        int i3 = 0, i4 = 0, i13 = 0, i14 = 0, i15 = 0, i38 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.com.adguard.android.management.filtering.b) o0).g;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).h1();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).u();
                    o5 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).q2();
                    o6 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).m0();
                    o7 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).T2();
                    o8 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    o9 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).X2();
                    o10 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).K2();
                    o11 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).Y2();
                    o12 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).b3();
                    o13 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).O2();
                    o14 = api.java.lang.Boolean.valueOf(i3);
                    o15 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).L2();
                    o16 = api.java.lang.Boolean.valueOf(i3);
                    o17 = ((api.com.adguard.android.management.filtering.b) self).z2();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).M2();
                    o18 = api.java.lang.Boolean.valueOf(i3);
                    o19 = ((api.com.adguard.android.management.filtering.b) self).A2();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    o20 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).u2();
                    o21 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).v2();
                    o22 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).D2();
                    o23 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).C2();
                    o24 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).W2();
                    o25 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    o26 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).w2();
                    o27 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).x2();
                    o28 = api.java.lang.Integer.valueOf(i3);
                    o29 = ((api.com.adguard.android.management.filtering.b) self).y2();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).Q2();
                    o30 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).R2();
                    o31 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).a3();
                    o32 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).P2();
                    o33 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).S2();
                    o34 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).Z2();
                    o35 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).N2();
                    o36 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).E();
                    o37 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.java.util.Map) o2).values();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i38 = ((api.java.util.Iterator) o3).hasNext();
                    o39 = o15;
                    i15 = 10;
                    if (i38 == 0) { block = 6; continue; }
                case 2:
                    o38 = ((api.java.util.Iterator) o3).next();
                    o38 = bridge.Runtime.cast(o38, api.D.a.class);
                    o40 = o3;
                    o3 = ((api.o1.m) o38).d();
                    o41 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    i15 = api.n6.q.x(o3, i15);
                    ((api.java.util.ArrayList) o14).$init(i15);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o3).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o42 = o3;
                    o3 = ((api.o1.m) o38).a();
                    o3 = api.m6.t.a(o15, o3);
                    ((api.java.util.Collection) o14).add(o3);
                    o3 = o42;
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o4, o14);
                    o15 = o39;
                    o3 = o40;
                    o14 = o41;
                    block = 1; continue;
                case 6:
                    o41 = o14;
                    o38 = api.n6.L.s(o4);
                    o2 = ((api.java.util.Map) o2).values();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.D.a.class);
                    o14 = ((api.o1.m) o4).d();
                    o40 = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    o42 = o13;
                    i13 = api.n6.q.x(o14, i15);
                    ((api.java.util.ArrayList) o2).$init(i13);
                    o13 = ((api.java.lang.Iterable) o14).iterator();
                case 9:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 11; continue; }
                case 10:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o15 = ((api.o1.m) o4).c();
                    o14 = api.m6.t.a(o14, o15);
                    ((api.java.util.Collection) o2).add(o14);
                    i15 = 10;
                    block = 9; continue;
                case 11:
                    api.n6.q.C(o3, o2);
                    o2 = o40;
                    o13 = o42;
                    i15 = 10;
                    block = 7; continue;
                case 12:
                    o42 = o13;
                    o2 = api.n6.L.s(o3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).d();
                    o40 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.com.adguard.android.management.filtering.b) self).a();
                    o44 = ((api.com.adguard.android.management.filtering.b) self).c();
                    i4 = ((api.com.adguard.android.management.filtering.b) self).g();
                    o45 = api.java.lang.Boolean.valueOf(i4);
                    o46 = ((api.com.adguard.android.management.filtering.b) self).v1();
                    o48 = ((api.com.adguard.android.management.filtering.b) self).r0();
                    o4 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    o15 = api.java.util.ArrayList.$allocate();
                    i13 = 10;
                    i13 = api.n6.q.x(o4, i13);
                    ((api.java.util.ArrayList) o15).$init(i13);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i13 = ((api.java.util.Iterator) o4).hasNext();
                    if (i13 == 0) { block = 15; continue; }
                case 14:
                    o13 = ((api.java.util.Iterator) o4).next();
                    o13 = bridge.Runtime.cast(o13, api.h1.d.class);
                    o14 = api.java.io.File.$allocate();
                    o43 = o4;
                    i4 = ((api.h1.d) o13).b();
                    o49 = o3;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o50 = o2;
                    o2 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o2 = ".txt";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.File) o14).$init(o1, o2);
                    o2 = ((api.java.io.File) o14).getAbsolutePath();
                    o3 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    i4 = ((api.h1.d) o13).b();
                    api.kotlin.jvm.internal.p.c(o2);
                    ((api.C.d) o3).g(i4, o2);
                    o2 = api.m6.t.a(o13, o2);
                    ((api.java.util.Collection) o15).add(o2);
                    o4 = o43;
                    o3 = o49;
                    o2 = o50;
                    block = 13; continue;
                case 15:
                    o50 = o2;
                    o49 = o3;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.b) o0).J2(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    o2 = ((api.com.adguard.android.management.filtering.b) o0).J2(o2);
                    o47 = api.n6.q.H0(o1, o2);
                    o1 = api.R.c.$allocate();
                    o4 = o1;
                    o13 = o42;
                    o14 = o41;
                    o2 = o15;
                    o15 = o39;
                    o39 = o50;
                    o41 = o49;
                    o42 = o44;
                    o43 = o45;
                    o44 = o46;
                    o45 = o48;
                    o46 = o2;
                    ((api.R.c) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, o46, o47);
                    return o1;
            }
        }
    }

    /** o2()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object o2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$e.$allocate();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).w2();
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).x2();
                    i4 = i1;
                    block = 4; continue;
                case 3:
                    i4 = i3;
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).w2();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).y2();
                case 6:
                    o5 = o1;
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o1 = ((api.com.adguard.android.management.filtering.b$c) o1).Z();
                    block = 6; continue;
                case 8:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Q2();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).R2();
                    i6 = i1;
                    block = 11; continue;
                case 10:
                    i6 = i3;
                case 11:
                    i7 = ((api.com.adguard.android.management.filtering.b) self).P2();
                    i8 = ((api.com.adguard.android.management.filtering.b) self).S2();
                    o1 = o0;
                    i3 = i4;
                    o4 = o5;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    ((api.com.adguard.android.management.filtering.a$c$e) o1).$init(i2, i3, o4, i5, i6, i7);
                    block = 13; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.a$c$e.$allocate();
                    i10 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i11 = ((api.com.adguard.android.management.filtering.b$c) o1).w();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o12 = ((api.com.adguard.android.management.filtering.b$c) o1).x();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i13 = ((api.com.adguard.android.management.filtering.b$c) o1).M();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i14 = ((api.com.adguard.android.management.filtering.b$c) o1).K();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i15 = ((api.com.adguard.android.management.filtering.b$c) o1).N();
                    o9 = o0;
                    ((api.com.adguard.android.management.filtering.a$c$e) o9).$init(i10, i11, o12, i13, i14, i15);
                case 13:
                    return o0;
            }
        }
    }

    /** p1()Z */
    public static int p1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.d.class);
                    o1 = ((api.h1.d) o1).c();
                    i1 = ((api.h1.b) o1).a();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** p2()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object p2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Y2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Y2();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).b3();
                    ((api.com.adguard.android.management.filtering.a$c$g) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Y2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i2 = ((api.com.adguard.android.management.filtering.b$c) o2).W();
                    ((api.com.adguard.android.management.filtering.a$c$g) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** q2()Z */
    public static int q2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** r0()Ljava/lang/String; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).r0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).C();
                case 2:
                    return o0;
            }
        }
    }

    /** r2()Lcom/adguard/android/management/filtering/b$c; */
    public static Object r2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.b$c.class);
        return o0;
    }

    /** s2(Ljava/util/List;)Ljava/util/Map; */
    public static Object s2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.h1.d.class);
                    i3 = ((api.h1.d) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o0 = ((api.C.d) o2).c(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.n6.q.m();
                case 8:
                    i5 = api.n6.q.x(o0, i1);
                    i5 = api.n6.L.d(i5);
                    i6 = 16;
                    i5 = api.H6.l.c(i5, i6);
                    o7 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o7).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.flm.protobuf.ActiveRulesInfoRaw.class);
                    i8 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getFilter_id();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o5 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getRules();
                    o5 = api.m6.t.a(o8, o5);
                    o8 = ((api.m6.n) o5).c();
                    o5 = ((api.m6.n) o5).d();
                    ((api.java.util.Map) o7).put(o8, o5);
                    block = 9; continue;
                case 11:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    i1 = api.n6.q.x(arg1, i1);
                    i1 = api.n6.L.d(i1);
                    i1 = api.H6.l.c(i1, i6);
                    ((api.java.util.LinkedHashMap) o5).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.h1.d.class);
                    i6 = ((api.h1.d) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o7).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    o6 = "";
                case 15:
                    ((api.java.util.Map) o5).put(o1, o6);
                    block = 12; continue;
                case 16:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    o1 = ((api.java.util.Map) o5).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.h1.d.class);
                    o7 = ((api.java.util.Map$Entry) o5).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i7 = ((api.java.lang.CharSequence) o7).length();
                    if (i7 <= 0) { block = 20; continue; }
                case 19:
                    i7 = i3;
                    block = 21; continue;
                case 20:
                    i7 = i2;
                case 21:
                    if (i7 != 0) { block = 23; continue; }
                case 22:
                    o8 = api.com.adguard.android.management.filtering.b.u;
                    o9 = api.com.adguard.android.management.filtering.b$i.$allocate();
                    ((api.com.adguard.android.management.filtering.b$i) o9).$init(o6);
                    ((api.F2.n) o8).k(o9);
                    i6 = ((api.h1.d) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.List) o0).add(o6);
                case 23:
                    if (i7 == 0) { block = 17; continue; }
                case 24:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) arg1).put(o6, o5);
                    block = 17; continue;
                case 25:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).d();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = api.com.adguard.android.management.filtering.b$f.c;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    ((api.java.util.Map) arg1).put(o1, o2);
                case 27:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).g();
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = api.com.adguard.android.management.filtering.b$b.c;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).G2();
                    ((api.java.util.Map) arg1).put(o1, o2);
                case 29:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ i3;
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).q;
                    o1 = ((api.p2.M) o1).getBackground();
                    o2 = api.com.adguard.android.management.filtering.b$h.$allocate();
                    ((api.com.adguard.android.management.filtering.b$h) o2).$init(o0, self, i4);
                    ((api.p2.O) o1).a(o2);
                case 31:
                    return arg1;
            }
        }
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        arg1 = api.n6.q.I0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).f3(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** t2()Z */
    public static int t2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).y();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** u0(I)Lh1/d; */
    public static Object u0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.h1.d.class);
                    i2 = ((api.h1.d) o2).b();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.h1.d.class);
                    return o1;
            }
        }
    }

    /** u2()Z */
    public static int u2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).r();
                case 3:
                    return i0;
            }
        }
    }

    /** v1()Ljava/lang/String; */
    public static Object v1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.t1.t) o0).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).o();
                case 2:
                    return o0;
            }
        }
    }

    /** v2()Z */
    public static int v2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** w1(Z)V */
    public static void w1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.r) o0).z(oA1);
        return;
    }

    /** w2()Z */
    public static int w2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).i();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).v();
                case 3:
                    return i0;
            }
        }
    }

    /** x2()I */
    public static int x2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).x();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).w();
                case 3:
                    return i0;
            }
        }
    }

    /** y1(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object y1(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.b) self).b(arg1);
        ((api.com.adguard.android.management.filtering.b) self).e3(oA1);
        return oA1;
    }

    /** y2()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object y2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).B();
                    i1 = (o0 instanceof api.h3.a$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.h3.a$b.class);
                    o0 = ((api.h3.a$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.h3.a$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).a0();
                    block = 6; continue;
                case 4:
                    o1 = api.h3.a$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).x();
                case 6:
                    return o0;
                case 7:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** z2()Ljava/lang/String; */
    public static Object z2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.t1.r) o0).D();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).r2();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).F();
                case 2:
                    return o0;
            }
        }
    }
}
