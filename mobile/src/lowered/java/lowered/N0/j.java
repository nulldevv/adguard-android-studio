package lowered.N0;

/** N0.j */
public final class j {
    /** LN0/j$a; */
    public static Object j;
    /** LC3/n; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object a;
    /** LG0/c; */
    public Object b;
    /** Lj1/c; */
    public Object c;
    /** LJ3/t; */
    public Object d;
    /** Ly2/j; */
    public Object e;
    /** Lm3/L; */
    public Object f;
    /** Ljava/util/HashMap; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N0.j$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N0.j$a) o0).$init(o1);
        api.N0.j.j = o0;
        o0 = api.C3.q.a;
        o1 = api.N0.j.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.N0.j.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LG0/c;Lj1/c;LJ3/t;Ly2/j;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "notificationIntentFactory";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N0.j) self).a = arg1;
        ((api.N0.j) self).b = arg2;
        ((api.N0.j) self).c = arg3;
        ((api.N0.j) self).d = arg4;
        ((api.N0.j) self).e = arg5;
        arg1 = "plus-manager-notification-assistant";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.N0.j) self).f = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.N0.j) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.N0.j) self).h = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.N0.j) self).i = arg1;
        return;
    }

    /** E(LN0/j;LL0/a;ILjava/lang/Object;)V */
    public static void E(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.N0.j) arg1).D(arg2);
                    return;
            }
        }
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.N0.j.k;
        return o0;
    }

    /** d(LN0/j;)Ljava/util/HashMap; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N0.j) arg1).i;
        return arg1;
    }

    /** e(LN0/j;)Ljava/util/HashMap; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N0.j) arg1).g;
        return arg1;
    }

    /** f(LN0/j;)Ljava/util/HashMap; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.N0.j) arg1).h;
        return arg1;
    }

    /** g(LN0/j;LJ4/a;Landroid/content/Context;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.N0.j) arg1).v(arg2, arg3);
        return;
    }

    /** h(LN0/j;LJ4/a;Lz1/j;Landroid/content/Context;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.N0.j) arg1).w(arg2, arg3, arg4);
        return;
    }

    /** i(LN0/j;LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.N0.j) arg1).x(arg2, arg3, arg4, arg5);
        return;
    }

    /** j(LN0/j;LJ4/a;Lz1/r;Landroid/content/Context;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.N0.j) arg1).A(arg2, arg3, arg4);
        return;
    }

    /** k(LN0/j;)V */
    public static void k(Object arg1) throws Throwable {
        ((api.N0.j) arg1).B();
        return;
    }

    /** l(LN0/j;LN0/k$j;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.N0.j) arg1).C(arg2);
        return;
    }

    /** m(LN0/j;LL0/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.N0.j) arg1).D(arg2);
        return;
    }

    /** n(LN0/j;LN0/k$n;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.N0.j) arg1).F(arg2);
        return;
    }

    /** o(LN0/j;LN0/k$s;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.N0.j) arg1).G(arg2);
        return;
    }

    /** A(LJ4/a;Lz1/r;Landroid/content/Context;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.z1.r) arg2).d();
                    i0 = -1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.N0.j$c.c;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                case 3:
                    if (iA2 == i0) { block = 15; continue; }
                case 4:
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i0 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.rD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.qD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationTrialExpirationExpired;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.tD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.sD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationTrialExpirationLessThanADay;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.vD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.uD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationOneDayTrialExpiration;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.xD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.wD;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationThreeDaysTrialExpiration;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                case 13:
                    iA2 = api.e.e.z;
                    ((api.J4.a) arg1).w(iA2);
                    arg2 = ((api.N0.j) self).e;
                    o0 = api.y2.k.AboutLicense;
                    arg2 = ((api.y2.j) arg2).b(arg3, o0);
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    arg3 = api.K4.c.Activity;
                    o0 = api.N0.j$h.$allocate();
                    ((api.N0.j$h) o0).$init(arg2);
                    ((api.J4.a) arg1).q(arg3, o0);
                case 15:
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$b.LicenseExpiration;
                    ((api.N0.j) self).q(o0);
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).q();
                    i0 = ((api.N0.j) self).H(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.N0.j.k;
                    o1 = "No needs to show \'license expired\' notification because it was shown earlier than 12 hours before";
                    ((api.C3.n) o0).debug(o1);
                    return;
                case 2:
                    o0 = api.com.adguard.android.storage.LicenseExpirationPeriod.AlreadyExpired;
                    o1 = ((api.N0.j) self).c;
                    o1 = ((api.j1.c) o1).q();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.z1.j) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.N0.j.k;
                    o1 = "No needs to show \'license expired\' notification: it has been shown previously";
                    ((api.C3.n) o0).debug(o1);
                    i0 = 1;
                    api.N0.j.E(self, o2, i0, o2);
                    return;
                case 10:
                    o1 = api.N0.j.k;
                    o2 = "Showing \'license expired\' notification";
                    ((api.C3.n) o1).debug(o2);
                    o1 = api.z1.j.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.j) o1).$init(o0, l2);
                    o0 = ((api.N0.j) self).i;
                    o2 = api.N0.j$i.$allocate();
                    ((api.N0.j$i) o2).$init(self, o1);
                    o3 = api.N0.j$j.e;
                    ((api.N0.j) self).J(o1, o0, o2, o3);
                    return;
            }
        }
    }

    /** C(LN0/k$j;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$b.TrialExpiration;
                    ((api.N0.j) self).q(o0);
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).t1();
                    i0 = ((api.N0.j) self).I(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'trial expired\' notification because it was shown earlier than 12 hours before";
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 2:
                    o0 = api.com.adguard.android.storage.TrialExpirationPeriod.AlreadyExpired;
                    o1 = ((api.N0.j) self).c;
                    o1 = ((api.j1.c) o1).t1();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.z1.r) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'trial expired\' notification: it has been shown previously";
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 10:
                    arg1 = ((api.N0.k$j) arg1).a();
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'trial expired\' notification: expiration date is unknown";
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 12:
                    l3 = api.java.lang.System.currentTimeMillis();
                    l5 = ((api.java.util.Date) arg1).getTime();
                    iA1 = ((api.N0.j) self).u(l3, l5);
                    i1 = 1;
                    if (iA1 <= i1) { block = 14; continue; }
                case 13:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'trial expired\' notification: it\'s too late";
                    ((api.C3.n) arg1).debug(o0);
                    api.N0.j.E(self, o2, i1, o2);
                    return;
                case 14:
                    arg1 = api.N0.j.k;
                    o1 = "Showing \'trial expired\' notification";
                    ((api.C3.n) arg1).debug(o1);
                    arg1 = api.z1.r.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.r) arg1).$init(o0, l1);
                    o0 = ((api.N0.j) self).h;
                    o1 = api.N0.j$k.$allocate();
                    ((api.N0.j$k) o1).$init(self, arg1);
                    o2 = api.N0.j$l.e;
                    ((api.N0.j) self).J(arg1, o0, o1, o2);
                    return;
            }
        }
    }

    /** D(LL0/a;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$b.Promo;
                    ((api.N0.j) self).q(o0);
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).d3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N0.j) self).c;
                    o1 = api.z1.b.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.b) o1).$init(l2);
                    ((api.j1.c) o0).u1(o1);
                case 2:
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).d3();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.z1.b) o0).a();
                    block = 5; continue;
                case 4:
                    l0 = 0L;
                case 5:
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = ((api.N0.j) self).u(l2, l0);
                    i1 = 14;
                    if (i0 < i1) { block = 7; continue; }
                case 6:
                    arg1 = api.z1.b.$allocate();
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.b) arg1).$init(l0);
                    o0 = ((api.N0.j) self).g;
                    o1 = api.N0.j$m.$allocate();
                    ((api.N0.j$m) o1).$init(self);
                    o2 = api.N0.j$n.e;
                    ((api.N0.j) self).J(arg1, o0, o1, o2);
                    block = 16; continue;
                case 7:
                    o0 = ((api.N0.j) self).r();
                    o1 = ((api.N0.j) self).c;
                    o1 = ((api.j1.c) o1).M();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.com.adguard.android.storage.PromoNotification) o1).getDaysAfterInstallation();
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    if (o0 == null) { block = 17; continue; }
                case 11:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o3 = api.com.adguard.android.storage.PromoNotification.Companion;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o2 = api.x5.e$a.ofOrNull$default(o3, i2, o5, i4, o5);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.storage.PromoNotification.class);
                    if (o2 == null) { block = 17; continue; }
                case 12:
                    i3 = ((api.com.adguard.android.storage.PromoNotification) o2).getDaysAfterInstallation();
                    if (i1 >= i3) { block = 14; continue; }
                case 13:
                    o5 = o2;
                case 14:
                    if (o5 == null) { block = 17; continue; }
                case 15:
                    o1 = api.N0.j.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Showing \'promo\' notification since ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " days after installation";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).debug(o0);
                    o0 = ((api.N0.j) self).g;
                    o1 = api.N0.j$o.$allocate();
                    ((api.N0.j$o) o1).$init(self, o5, arg1);
                    arg1 = api.N0.j$p.e;
                    ((api.N0.j) self).J(o5, o0, o1, arg1);
                case 16:
                    return;
                case 17:
                    arg1 = api.N0.j.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No needs to show \'promo\' notification: days after installation=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ", the last shown notification days=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) arg1).debug(o0);
                    return;
            }
        }
    }

    /** F(LN0/k$n;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$b.LicenseExpiration;
                    ((api.N0.j) self).q(o0);
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).q();
                    i0 = ((api.N0.j) self).H(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'license expiration\' notification because it was shown earlier than 12 hours before";
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 2:
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).d3();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.N0.j) self).c;
                    ((api.j1.c) o0).u1(o1);
                case 4:
                    o0 = ((api.N0.j) self).s(arg1);
                    if (o0 == null) { block = 13; continue; }
                case 5:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                    i3 = ((api.java.lang.Number) o0).intValue();
                    o4 = api.com.adguard.android.storage.LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;
                    i4 = ((api.com.adguard.android.storage.LicenseExpirationPeriod) o4).getCode();
                    if (i3 > i4) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    arg1 = api.com.adguard.android.storage.LicenseExpirationPeriod.Companion;
                    i0 = 2;
                    arg1 = api.x5.e$a.ofOrNull$default(arg1, i2, o1, i0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.storage.LicenseExpirationPeriod.class);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.N0.j.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No needs to show \'license expiration\' notification: no license expiration period found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o1 = " days before expiration";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 11:
                    o0 = api.N0.j.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Showing \'license expiration\' notification ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " days before the license expires";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(o1);
                    o0 = api.z1.j.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.j) o0).$init(arg1, l1);
                    arg1 = ((api.N0.j) self).i;
                    o1 = api.N0.j$s.$allocate();
                    ((api.N0.j$s) o1).$init(self, o0);
                    o2 = api.N0.j$t.e;
                    ((api.N0.j) self).J(o0, arg1, o1, o2);
                    return;
                case 12:
                    o0 = api.N0.j.k;
                    arg1 = ((api.N0.j) self).s(arg1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No needs to show \'license expiration\' notification: it\'s too early, days before expiration=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    arg1 = ((api.N0.j) self).c;
                    ((api.j1.c) arg1).z2(o1);
                    return;
                case 13:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'license expiration\' notification: license is lifetime";
                    ((api.C3.n) arg1).debug(o0);
                    arg1 = ((api.N0.j) self).c;
                    ((api.j1.c) arg1).z2(o1);
                    return;
            }
        }
    }

    /** G(LN0/k$s;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$b.TrialExpiration;
                    ((api.N0.j) self).q(o0);
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).t1();
                    i0 = ((api.N0.j) self).I(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.j.k;
                    o0 = "No needs to show \'trial expiration\' notification because it was shown earlier than 12 hours before";
                    ((api.C3.n) arg1).debug(o0);
                    return;
                case 2:
                    o0 = ((api.N0.j) self).c;
                    o0 = ((api.j1.c) o0).d3();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.N0.j) self).c;
                    ((api.j1.c) o0).u1(o1);
                case 4:
                    o0 = ((api.N0.j) self).t(arg1);
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o3 = api.com.adguard.android.storage.TrialExpirationPeriod.ThreeDaysBeforeExpiration;
                    i3 = ((api.com.adguard.android.storage.TrialExpirationPeriod) o3).getCode();
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    o0 = api.com.adguard.android.storage.TrialExpirationPeriod.Companion;
                    i2 = 2;
                    o0 = api.x5.e$a.ofOrNull$default(o0, iA1, o1, i2, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TrialExpirationPeriod.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.N0.j.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No needs to show \'trial expiration\' notification: no trial expiration period found for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = " days before expiration";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return;
                case 11:
                    o1 = api.N0.j.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Showing \'trial expiration\' notification ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = " days before the trial expires";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).debug(arg1);
                    arg1 = api.z1.r.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.z1.r) arg1).$init(o0, l1);
                    o0 = ((api.N0.j) self).h;
                    o1 = api.N0.j$u.$allocate();
                    ((api.N0.j$u) o1).$init(self, arg1);
                    o2 = api.N0.j$v.e;
                    ((api.N0.j) self).J(arg1, o0, o1, o2);
                    return;
                case 12:
                    o0 = api.N0.j.k;
                    arg1 = ((api.N0.j) self).t(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No needs to show \'trial expiration\' notification: it\'s too early, days before expiration=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return;
            }
        }
    }

    /** H(Lz1/j;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.z1.j) arg1).c();
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    l0 = l0 - l2;
                    l2 = 43200000L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** I(Lz1/r;)Z */
    public static int I(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.z1.r) arg1).c();
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    l0 = l0 - l2;
                    l2 = 43200000L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V */
    public static void J(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.N0.j) self).b;
        o1 = api.G0.a.License;
        o2 = api.N0.j$w.$allocate();
        ((api.N0.j$w) o2).$init(arg3);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        arg3 = api.S4.f$a.b(o0, o1, o2, o3, i4, o5);
        i0 = ((api.S4.e) arg3).a();
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.java.util.Map) arg2).put(o0, arg3);
        arg2 = ((api.N0.j) self).c;
        ((api.kotlin.jvm.functions.Function2) arg4).invoke(arg2, arg1);
        return;
    }

    /** a(LN0/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "plusState";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N0.j) self).f;
        o1 = api.N0.j$r.$allocate();
        ((api.N0.j$r) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N0.j) self).f;
        o1 = api.N0.j$q.$allocate();
        ((api.N0.j$q) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.N0.j) self).b;
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.S4.e.class);
                    ((api.S4.b) o2).k(o1);
                    block = 1; continue;
                case 3:
                    ((api.java.util.Map) arg1).clear();
                    return;
            }
        }
    }

    /** q(LN0/j$b;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.j$c.d;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.N0.j) self).h;
                    ((api.N0.j) self).p(arg1);
                    arg1 = ((api.N0.j) self).g;
                    ((api.N0.j) self).p(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.N0.j) self).i;
                    ((api.N0.j) self).p(arg1);
                    arg1 = ((api.N0.j) self).g;
                    ((api.N0.j) self).p(arg1);
                case 5:
                    return;
            }
        }
    }

    /** r()Ljava/lang/Integer; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T3.c.a;
                    o1 = ((api.N0.j) self).a;
                    o0 = ((api.T3.c) o0).e(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.android.content.pm.PackageInfo) o0).firstInstallTime;
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = ((api.N0.j) self).u(l2, l0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** s(LN0/k$n;)Ljava/lang/Integer; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.k$n) arg1).b();
                    i1 = (o0 instanceof api.N0.k$l$d ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.N0.k$l$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = (o0 instanceof api.N0.k$l$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    i0 = (o0 instanceof api.N0.k$l$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.N0.k$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.k$l$c.class);
                    arg1 = ((api.N0.k$l$c) arg1).a();
                    l0 = ((api.java.util.Date) arg1).getTime();
                    l2 = api.java.lang.System.currentTimeMillis();
                    iA1 = ((api.N0.j) self).u(l0, l2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 8:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t(LN0/k$s;)Ljava/lang/Integer; */
    public static Object t(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.N0.k$s) arg1).a();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) arg1).getTime();
                    l2 = api.java.lang.System.currentTimeMillis();
                    iA1 = ((api.N0.j) self).u(l0, l2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** u(JJ)I */
    public static int u(Object self, long arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.L5.g.a;
        arg2 = ((api.L5.g) o0).a(arg2);
        arg1 = ((api.L5.g) o0).a(arg1);
        arg1 = arg1 - arg2;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        arg2 = 4725570615333879808L;
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(arg2));
        iA1 = api.v7.a.c(Double.longBitsToDouble(arg1));
        return iA1;
    }

    /** v(LJ4/a;Landroid/content/Context;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e7.s.$allocate();
                    i1 = api.e.l.j4;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.l.i4;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.z.d.CallToBuyNotificationOne;
                    ((api.e7.s) o0).$init(o1, o2, o3);
                    o1 = api.e7.s.$allocate();
                    i2 = api.e.l.n4;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.l.m4;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = api.z.d.CallToBuyNotificationTwo;
                    ((api.e7.s) o1).$init(o2, o3, o4);
                    o2 = api.e7.s.$allocate();
                    i3 = api.e.l.l4;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.l.k4;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = api.z.d.CallToBuyNotificationThree;
                    ((api.e7.s) o2).$init(o3, o4, o5);
                    o3 = api.e7.s.$allocate();
                    i4 = api.e.l.h4;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i5 = api.e.l.g4;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o6 = api.z.d.CallToBuyNotificationFour;
                    ((api.e7.s) o3).$init(o4, o5, o6);
                    o0 = new api.e7.s[] {(api.e7.s) o0, (api.e7.s) o1, (api.e7.s) o2, (api.e7.s) o3};
                    o0 = api.f7.q.p(o0);
                    o0 = api.f7.q.f(o0);
                    o0 = api.f7.q.l0(o0);
                    o0 = bridge.Runtime.cast(o0, api.e7.s.class);
                    o1 = ((api.J4.a) arg1).p();
                    o2 = ((api.e7.s) o0).d();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.i5.c) o1).g(i2);
                    o1 = ((api.J4.a) arg1).j();
                    o2 = ((api.e7.s) o0).e();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.i5.c) o1).g(i2);
                    o1 = ((api.N0.j) self).d;
                    o2 = api.J3.b.$allocate();
                    o0 = ((api.e7.s) o0).f();
                    o0 = bridge.Runtime.cast(o0, api.z.d.class);
                    o0 = ((api.z.d) o0).getTitle();
                    o3 = api.z.e.Background;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o2).$init(o0, o3);
                    ((api.J3.t) o1).c(o2);
                    i0 = api.e.e.z;
                    ((api.J4.a) arg1).w(i0);
                    o0 = ((api.N0.j) self).e;
                    o1 = api.y2.k.CallToBuy;
                    arg2 = ((api.y2.j) o0).b(arg2, o1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.K4.c.Activity;
                    o1 = api.N0.j$d.$allocate();
                    ((api.N0.j$d) o1).$init(arg2);
                    ((api.J4.a) arg1).q(o0, o1);
                case 2:
                    return;
            }
        }
    }

    /** w(LJ4/a;Lz1/j;Landroid/content/Context;)V */
    public static void w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.z1.j) arg2).d();
                    i0 = -1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.N0.j$c.b;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                case 3:
                    if (iA2 == i0) { block = 15; continue; }
                case 4:
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i0 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.Df;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.Cf;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationExpiredLicenseExpiration;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.Ff;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.Ef;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationLicenseExpirationLessThanADay;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.Hf;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.Gf;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationLicenseExpirationOneDayTitle;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.Jf;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.J4.a) arg1).j();
                    i0 = api.e.l.If;
                    ((api.i5.c) arg2).g(i0);
                    arg2 = ((api.N0.j) self).d;
                    o0 = api.J3.b.$allocate();
                    o1 = api.z.d.NotificationLicenseExpirationTwoWeeks;
                    o1 = ((api.z.d) o1).getTitle();
                    o2 = api.z.e.Background;
                    o2 = ((api.z.e) o2).getTitle();
                    ((api.J3.b) o0).$init(o1, o2);
                    ((api.J3.t) arg2).c(o0);
                case 13:
                    iA2 = api.e.e.z;
                    ((api.J4.a) arg1).w(iA2);
                    arg2 = ((api.N0.j) self).e;
                    o0 = api.y2.k.AboutLicense;
                    arg2 = ((api.y2.j) arg2).b(arg3, o0);
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    arg3 = api.K4.c.Activity;
                    o0 = api.N0.j$e.$allocate();
                    ((api.N0.j$e) o0).$init(arg2);
                    ((api.J4.a) arg1).q(arg3, o0);
                case 15:
                    return;
            }
        }
    }

    /** x(LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V */
    public static void x(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L0.a) arg3).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg3 == null) { block = 7; continue; }
                case 4:
                    arg3 = ((api.L0.a) arg3).b();
                    if (arg3 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.java.lang.Number) arg3).intValue();
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    o1 = arg3;
                case 7:
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    iA3 = ((api.java.lang.Integer) o1).intValue();
                    ((api.N0.j) self).y(arg1, arg2, arg4, iA3);
                    return;
                case 10:
                    ((api.N0.j) self).z(arg1, arg2, arg4);
                    return;
            }
        }
    }

    /** y(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.e.z;
                    ((api.J4.a) arg1).w(i0);
                    o0 = ((api.N0.j) self).e;
                    o1 = api.y2.k.Promo;
                    o0 = ((api.y2.j) o0).b(arg3, o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.K4.c.Activity;
                    o2 = api.N0.j$f.$allocate();
                    ((api.N0.j$f) o2).$init(o0);
                    ((api.J4.a) arg1).q(o1, o2);
                case 2:
                    o0 = api.N0.j$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 3:
                    i0 = 2;
                    o1 = "getString(...)";
                    if (iA2 == i0) { block = 11; continue; }
                case 4:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 5:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 6:
                    i0 = 5;
                    if (iA2 == i0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.nt;
                    ((api.i5.c) arg2).g(i0);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.mt;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    ((api.i5.c) arg1).h(arg2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialAvailableTenDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    oA4 = api.z.e.Background;
                    oA4 = ((api.z.e) oA4).getTitle();
                    ((api.J3.b) arg2).$init(arg3, oA4);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.ht;
                    ((api.i5.c) arg2).g(i0);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.gt;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    ((api.i5.c) arg1).h(arg2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialAvailableEightDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    oA4 = api.z.e.Background;
                    oA4 = ((api.z.e) oA4).getTitle();
                    ((api.J3.b) arg2).$init(arg3, oA4);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.kt;
                    ((api.i5.c) arg2).g(i0);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.jt;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    ((api.i5.c) arg1).h(arg2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialAvailableFiveDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    oA4 = api.z.e.Background;
                    oA4 = ((api.z.e) oA4).getTitle();
                    ((api.J3.b) arg2).$init(arg3, oA4);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.l.pt;
                    ((api.i5.c) arg2).g(i0);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.ot;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    ((api.i5.c) arg1).h(arg2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialAvailableTwoDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    oA4 = api.z.e.Background;
                    oA4 = ((api.z.e) oA4).getTitle();
                    ((api.J3.b) arg2).$init(arg3, oA4);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J4.a) arg1).p();
                    i0 = api.e.j.j;
                    o1 = api.java.lang.Integer.valueOf(arg4);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i2 = 0;
                    o2 = null;
                    arg3 = api.y3.k.c(arg3, i0, arg4, i2, o1);
                    ((api.i5.c) arg2).h(arg3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.lt;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialAvailableOneDay;
                    arg3 = ((api.z.d) arg3).getTitle();
                    oA4 = api.z.e.Background;
                    oA4 = ((api.z.e) oA4).getTitle();
                    ((api.J3.b) arg2).$init(arg3, oA4);
                    ((api.J3.t) arg1).c(arg2);
                case 13:
                    return;
            }
        }
    }

    /** z(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V */
    public static void z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.e.z;
                    ((api.J4.a) arg1).w(i0);
                    o0 = ((api.N0.j) self).e;
                    o1 = api.y2.k.Promo;
                    arg3 = ((api.y2.j) o0).b(arg3, o1);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = api.K4.c.Activity;
                    o1 = api.N0.j$g.$allocate();
                    ((api.N0.j$g) o1).$init(arg3);
                    ((api.J4.a) arg1).q(o0, o1);
                case 2:
                    arg3 = api.N0.j$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) arg3)[iA2];
                    iA3 = 1;
                    if (iA2 == iA3) { block = 12; continue; }
                case 3:
                    iA3 = 2;
                    if (iA2 == iA3) { block = 11; continue; }
                case 4:
                    iA3 = 3;
                    if (iA2 == iA3) { block = 10; continue; }
                case 5:
                    iA3 = 4;
                    if (iA2 == iA3) { block = 9; continue; }
                case 6:
                    iA3 = 5;
                    if (iA2 == iA3) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg2 = ((api.J4.a) arg1).p();
                    iA3 = api.e.l.xt;
                    ((api.i5.c) arg2).g(iA3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.wt;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialUnavailableTenDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    o0 = api.z.e.Background;
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) arg2).$init(arg3, o0);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J4.a) arg1).p();
                    iA3 = api.e.l.rt;
                    ((api.i5.c) arg2).g(iA3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.qt;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialUnavailableEightDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    o0 = api.z.e.Background;
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) arg2).$init(arg3, o0);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J4.a) arg1).p();
                    iA3 = api.e.l.tt;
                    ((api.i5.c) arg2).g(iA3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.st;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialUnavailableFiveDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    o0 = api.z.e.Background;
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) arg2).$init(arg3, o0);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J4.a) arg1).p();
                    iA3 = api.e.l.zt;
                    ((api.i5.c) arg2).g(iA3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.yt;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialUnavailableTwoDays;
                    arg3 = ((api.z.d) arg3).getTitle();
                    o0 = api.z.e.Background;
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) arg2).$init(arg3, o0);
                    ((api.J3.t) arg1).c(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J4.a) arg1).p();
                    iA3 = api.e.l.vt;
                    ((api.i5.c) arg2).g(iA3);
                    arg1 = ((api.J4.a) arg1).j();
                    iA2 = api.e.l.ut;
                    ((api.i5.c) arg1).g(iA2);
                    arg1 = ((api.N0.j) self).d;
                    arg2 = api.J3.b.$allocate();
                    arg3 = api.z.d.NotificationTrialUnavailableOneDay;
                    arg3 = ((api.z.d) arg3).getTitle();
                    o0 = api.z.e.Background;
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) arg2).$init(arg3, o0);
                    ((api.J3.t) arg1).c(arg2);
                case 13:
                    return;
            }
        }
    }
}
