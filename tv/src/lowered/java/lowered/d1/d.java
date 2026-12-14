package lowered.d1;

/** d1.d */
public final class d {
    /** Lt1/W; */
    public Object c;
    public boolean d;

    /** <init>(Lt1/W;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.d1.d) self).c = arg1;
        return;
    }

    /** A1()Z */
    public static int A1(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d1.d) self).d;
        return i0;
    }

    /** B1(Z)V */
    public static void B1(Object self, int arg1) throws Throwable {
        ((api.d1.d) self).d = arg1;
        return;
    }

    /** D1(Z)V */
    public static void D1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d1.d) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.W) o0).v(oA1);
        return;
    }

    /** G()Lo1/r; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o1 = ((api.t1.W) o0).G();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.o1.r) o1).d();
                    o2 = ((api.d1.d) self).j2(o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o0 = api.o1.r.b(o1, o2, l3, i5, o6);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** O0()Z */
    public static int O0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.d1.d$a.a;
                    i0 = ((api.d1.d$a) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).z0();
        return o0;
    }

    /** R1()Z */
    public static int R1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.d1.d$a.a;
                    i0 = ((api.d1.d$a) o0).d();
                case 3:
                    return i0;
            }
        }
    }

    /** S1()Ljava/util/List; */
    public static Object S1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).s();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = api.com.adguard.android.model.Card.Companion;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o2 = api.t4.e$a.ofOrNull$default(o3, i2, o5, i4, o5);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 5:
                    o0 = api.d1.d$a.a;
                    o1 = ((api.d1.d$a) o0).f();
                case 6:
                    return o1;
            }
        }
    }

    /** T1()Z */
    public static int T1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).h();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.d1.d$a.a;
                    i0 = ((api.d1.d$a) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** U1()Z */
    public static int U1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).x();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.d1.d$a.a;
                    i0 = ((api.d1.d$a) o0).i();
                case 3:
                    return i0;
            }
        }
    }

    /** V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).f();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** W1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).t();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** X1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** Y1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object Y1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).B();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** Z(Lo1/r;)V */
    public static void Z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).c;
        ((api.t1.W) o0).Z(arg1);
        return;
    }

    /** Z1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object Z1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** a2()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object a2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** b2()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object b2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** c2()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).A();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** d2()Lcom/adguard/android/storage/DatePeriod; */
    public static Object d2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).w();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** e2()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** f2()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object f2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** g2()Z */
    public static int g2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).m();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.d1.d$a.a;
                    i0 = ((api.d1.d$a) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** h0()Lo1/b; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).c;
        o0 = ((api.t1.W) o0).h0();
        return o0;
    }

    /** h2()Ljava/lang/String; */
    public static Object h2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** i()Lo1/j; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o1 = ((api.t1.W) o0).i();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.o1.j) o1).d();
                    o2 = ((api.d1.d) self).i2(o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o0 = api.o1.j.b(o1, o2, l3, i5, o6);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** i2(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object i2(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.d1.d$a.a;
                    arg1 = ((api.d1.d$a) arg1).j();
                case 2:
                    return arg1;
            }
        }
    }

    /** j2(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object j2(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.d1.d$a.a;
                    arg1 = ((api.d1.d$a) arg1).l();
                case 2:
                    return arg1;
            }
        }
    }

    /** l()Lcom/adguard/android/storage/PromoNotification; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d1.d) self).c;
                    o0 = ((api.t1.W) o0).u();
                    i1 = (o0 instanceof api.h3.a$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.h3.a$b.class);
                    o0 = ((api.h3.a$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.PromoNotification.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.h3.a$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.d1.d$a.a;
                    o0 = ((api.d1.d$a) o0).k();
                    block = 6; continue;
                case 4:
                    o1 = api.h3.a$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return o0;
                case 7:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** o(Lcom/adguard/android/storage/PromoNotification;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).c;
        ((api.t1.W) o0).o(arg1);
        return;
    }

    /** q(Lo1/j;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).c;
        ((api.t1.W) o0).q(arg1);
        return;
    }

    /** z(Lo1/b;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.d1.d) self).c;
        ((api.t1.W) o0).z(arg1);
        return;
    }

    /** z0()Ld0/a; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i12 = 0, i13 = 0, i14 = 0, i16 = 0, i18 = 0;
        o1 = ((api.d1.d) self).d2();
        o2 = ((api.d1.d) self).Y1();
        o3 = ((api.d1.d) self).W1();
        o4 = ((api.d1.d) self).e2();
        o5 = ((api.d1.d) self).f2();
        o6 = ((api.d1.d) self).X1();
        o7 = ((api.d1.d) self).b2();
        o8 = ((api.d1.d) self).c2();
        o9 = ((api.d1.d) self).a2();
        o10 = ((api.d1.d) self).Z1();
        o11 = ((api.d1.d) self).V1();
        i12 = ((api.d1.d) self).R1();
        i13 = ((api.d1.d) self).T1();
        i14 = ((api.d1.d) self).O0();
        o15 = ((api.d1.d) self).h2();
        o17 = ((api.d1.d) self).S1();
        i16 = ((api.d1.d) self).U1();
        i18 = ((api.d1.d) self).g2();
        o19 = api.d0.a.$allocate();
        o0 = o19;
        o12 = api.java.lang.Boolean.valueOf(i12);
        o13 = api.java.lang.Boolean.valueOf(i13);
        o14 = api.java.lang.Boolean.valueOf(i14);
        o16 = api.java.lang.Boolean.valueOf(i16);
        o18 = api.java.lang.Boolean.valueOf(i18);
        ((api.d0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
        return o19;
    }
}
