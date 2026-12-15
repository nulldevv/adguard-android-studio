package lowered.S2;

/** SecurityCertificateViewModel.kt (S2.i) */
public final class SecurityCertificateViewModel {
    /** LS2/i$c; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LJ/n; */
    public Object magiskHelper;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object liveData;
    /** Lg5/l; */
    public Object exportCertificateStateLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S2.SecurityCertificateViewModel$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S2.SecurityCertificateViewModel$c) o0).$init(o1);
        api.S2.SecurityCertificateViewModel.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.S2.SecurityCertificateViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.S2.SecurityCertificateViewModel.j = o0;
        return;
    }

    /** <init>(LJ/i;LJ/n;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object httpsFilteringManager, Object magiskHelper, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "magiskHelper";
        api.kotlin.jvm.internal.Intrinsics.g(magiskHelper, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.S2.SecurityCertificateViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.S2.SecurityCertificateViewModel) self).magiskHelper = magiskHelper;
        ((api.S2.SecurityCertificateViewModel) self).bus = bus;
        httpsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) httpsFilteringManager).$init();
        ((api.S2.SecurityCertificateViewModel) self).liveData = httpsFilteringManager;
        httpsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) httpsFilteringManager).$init();
        ((api.S2.SecurityCertificateViewModel) self).exportCertificateStateLiveData = httpsFilteringManager;
        httpsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        magiskHelper = null;
        i0 = 1;
        ((api.C5.OptionalHolder) httpsFilteringManager).$init(magiskHelper, i0, magiskHelper);
        ((api.S2.SecurityCertificateViewModel) self).configurationHolder = httpsFilteringManager;
        httpsFilteringManager = "ca-details-vm";
        httpsFilteringManager = ((api.m3.Threading) threading).b(httpsFilteringManager);
        ((api.S2.SecurityCertificateViewModel) self).singleThread = httpsFilteringManager;
        httpsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) httpsFilteringManager).$init();
        ((api.S2.SecurityCertificateViewModel) self).subscriptions = httpsFilteringManager;
        o5 = api.S2.SecurityCertificateViewModel$a.$allocate();
        ((api.S2.SecurityCertificateViewModel$a) o5).$init(self);
        magiskHelper = api.J.HttpsFilteringManager$c$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(magiskHelper);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        magiskHelper = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) httpsFilteringManager).add(magiskHelper);
        o5 = api.S2.SecurityCertificateViewModel$b.$allocate();
        ((api.S2.SecurityCertificateViewModel$b) o5).$init(self);
        magiskHelper = api.J.HttpsFilteringManager$c$a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(magiskHelper);
        magiskHelper = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) httpsFilteringManager).add(magiskHelper);
        return;
    }

    /** a(LS2/i;Ljava/util/Date;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.S2.SecurityCertificateViewModel) arg1).h(arg2);
        return iA0;
    }

    /** b(LS2/i;LI5/b;LJ/l;IZZ)LS2/i$d; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        arg1 = ((api.S2.SecurityCertificateViewModel) arg1).n(arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** c(LS2/i;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.S2.SecurityCertificateViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** d(LS2/i;)LJ/i; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.S2.SecurityCertificateViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** e(LS2/i;)LJ/n; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.S2.SecurityCertificateViewModel) arg1).magiskHelper;
        return arg1;
    }

    /** f(LS2/i;LJ/i$c$b;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.S2.SecurityCertificateViewModel) arg1).q(arg2);
        return;
    }

    /** g(LS2/i;LJ/i$c$a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.S2.SecurityCertificateViewModel) arg1).r(arg2);
        return;
    }

    /** h(Ljava/util/Date;)Z */
    public static int h(Object self, Object certDate) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o0).$init();
        iA1 = ((api.java.util.Date) certDate).before(o0);
        return iA1;
    }

    /** i(Lt7/a;)V */
    public static void i(Object self, Object payload) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "payload";
        api.kotlin.jvm.internal.Intrinsics.g(payload, o0);
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$f.$allocate();
        ((api.S2.SecurityCertificateViewModel$f) o1).$init(self, payload);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Lt7/a;)V */
    public static void j(Object self, Object payload) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "payload";
        api.kotlin.jvm.internal.Intrinsics.g(payload, o0);
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$g.$allocate();
        ((api.S2.SecurityCertificateViewModel$g) o1).$init(self, payload);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object onMoved) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "onMoved";
        api.kotlin.jvm.internal.Intrinsics.g(onMoved, o0);
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$h.$allocate();
        ((api.S2.SecurityCertificateViewModel$h) o1).$init(onMoved, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Landroid/net/Uri;)V */
    public static void l(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).httpsFilteringManager;
        o1 = api.J.SecurityCertificateType.Personal;
        ((api.J.HttpsFilteringManager) o0).E8(uri, o1);
        return;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).httpsFilteringManager;
        o1 = api.J.SecurityCertificateType.Personal;
        o0 = ((api.J.HttpsFilteringManager) o0).K5(o1);
        return o0;
    }

    /** n(LI5/b;LJ/l;IZZ)LS2/i$d; */
    public static Object n(Object self, Object rootState, Object httpsFilteringState, int magiskVersion, int httpsFilteringEnabled, int certificateInstalled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = rootState;
                    o8 = httpsFilteringState;
                    i9 = magiskVersion;
                    i10 = httpsFilteringEnabled;
                    i11 = certificateInstalled;
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.CertificateInfo) o0).g();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = -1;
                    block = 6; continue;
                case 5:
                    o1 = api.S2.SecurityCertificateViewModel$e.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 6:
                    i1 = 3;
                    i2 = 2;
                    i3 = 1;
                    switch (i0) {
                        case -1: block = 76; continue;
                        case 0: block = 7; continue;
                        case 1: block = 71; continue;
                        case 2: block = 60; continue;
                        case 3: block = 55; continue;
                        case 4: block = 50; continue;
                        case 5: block = 50; continue;
                        case 6: block = 45; continue;
                        case 7: block = 34; continue;
                        case 8: block = 23; continue;
                        case 9: block = 18; continue;
                        case 10: block = 18; continue;
                        case 11: block = 13; continue;
                        case 12: block = 13; continue;
                        case 13: block = 8; continue;
                        case 14: block = 8; continue;
                        case 15: block = 8; continue;
                        case 16: block = 8; continue;
                    }
                case 7:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 8:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 10:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o12 = api.S2.SecurityCertificateViewModel$y.$allocate();
                    o0 = o12;
                    o1 = rootState;
                    i2 = magiskVersion;
                    o3 = self;
                    i4 = httpsFilteringEnabled;
                    i5 = certificateInstalled;
                    ((api.S2.SecurityCertificateViewModel$y) o0).$init(o1, i2, o3, i4, i5);
                    o0 = api.S2.SecurityCertificateViewModel$z.$allocate();
                    ((api.S2.SecurityCertificateViewModel$z) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 12:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 13:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 15:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o12 = api.S2.SecurityCertificateViewModel$w.$allocate();
                    o0 = o12;
                    o1 = rootState;
                    i2 = magiskVersion;
                    o3 = self;
                    i4 = httpsFilteringEnabled;
                    i5 = certificateInstalled;
                    ((api.S2.SecurityCertificateViewModel$w) o0).$init(o1, i2, o3, i4, i5);
                    o0 = api.S2.SecurityCertificateViewModel$x.$allocate();
                    ((api.S2.SecurityCertificateViewModel$x) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 17:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 18:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 20:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o12 = api.S2.SecurityCertificateViewModel$u.$allocate();
                    o0 = o12;
                    o1 = rootState;
                    i2 = magiskVersion;
                    o3 = self;
                    i4 = httpsFilteringEnabled;
                    i5 = certificateInstalled;
                    ((api.S2.SecurityCertificateViewModel$u) o0).$init(o1, i2, o3, i4, i5);
                    o0 = api.S2.SecurityCertificateViewModel$v.$allocate();
                    ((api.S2.SecurityCertificateViewModel$v) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).w(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 22:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 23:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.S2.SecurityCertificateViewModel$n.$allocate();
                    ((api.S2.SecurityCertificateViewModel$n) o0).$init(self, i10, i11);
                    o1 = api.S2.SecurityCertificateViewModel$o.$allocate();
                    ((api.S2.SecurityCertificateViewModel$o) o1).$init(i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).y(httpsFilteringState, o0, o1);
                    block = 80; continue;
                case 25:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 26:
                    o0 = api.J.RootGeneration.Companion;
                    o4 = o7;
                    o4 = bridge.Runtime.cast(o4, api.I5.RootState$c.class);
                    o4 = ((api.I5.RootState$c) o4).a();
                    o4 = ((api.J.RootGeneration$a) o0).a(o4, i9);
                    o0 = api.S2.SecurityCertificateViewModel$e.a;
                    i5 = ((api.java.lang.Enum) o4).ordinal();
                    i0 = ((int[]) o0)[i5];
                    if (i0 == i3) { block = 32; continue; }
                case 27:
                    if (i0 == i2) { block = 31; continue; }
                case 28:
                    if (i0 != i1) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 31:
                    o12 = api.S2.SecurityCertificateViewModel$r.$allocate();
                    o0 = o12;
                    o1 = o4;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$r) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$t.$allocate();
                    ((api.S2.SecurityCertificateViewModel$t) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 32:
                    o12 = api.S2.SecurityCertificateViewModel$p.$allocate();
                    o0 = o12;
                    o1 = o4;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$p) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$q.$allocate();
                    ((api.S2.SecurityCertificateViewModel$q) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 33:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 34:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 36:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 44; continue; }
                case 37:
                    o0 = api.J.RootGeneration.Companion;
                    o4 = o7;
                    o4 = bridge.Runtime.cast(o4, api.I5.RootState$c.class);
                    o4 = ((api.I5.RootState$c) o4).a();
                    o4 = ((api.J.RootGeneration$a) o0).a(o4, i9);
                    o0 = api.S2.SecurityCertificateViewModel$e.a;
                    i5 = ((api.java.lang.Enum) o4).ordinal();
                    i0 = ((int[]) o0)[i5];
                    if (i0 == i3) { block = 43; continue; }
                case 38:
                    if (i0 == i2) { block = 42; continue; }
                case 39:
                    if (i0 != i1) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 42:
                    o12 = api.S2.SecurityCertificateViewModel$l.$allocate();
                    o0 = o12;
                    o1 = o4;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$l) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$m.$allocate();
                    ((api.S2.SecurityCertificateViewModel$m) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 43:
                    o12 = api.S2.SecurityCertificateViewModel$j.$allocate();
                    o0 = o12;
                    o1 = o4;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$j) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$k.$allocate();
                    ((api.S2.SecurityCertificateViewModel$k) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 44:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 45:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 47; continue; }
                case 46:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 47:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o12 = api.S2.SecurityCertificateViewModel$H.$allocate();
                    o0 = o12;
                    o1 = rootState;
                    i2 = magiskVersion;
                    o3 = self;
                    i4 = httpsFilteringEnabled;
                    i5 = certificateInstalled;
                    ((api.S2.SecurityCertificateViewModel$H) o0).$init(o1, i2, o3, i4, i5);
                    o0 = api.S2.SecurityCertificateViewModel$i.$allocate();
                    ((api.S2.SecurityCertificateViewModel$i) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).w(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 49:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 50:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 52:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    o0 = api.S2.SecurityCertificateViewModel$d$b$k.$allocate();
                    o1 = api.J.RootGeneration.Companion;
                    o2 = o7;
                    o2 = bridge.Runtime.cast(o2, api.I5.RootState$c.class);
                    o3 = ((api.I5.RootState$c) o2).a();
                    o1 = ((api.J.RootGeneration$a) o1).a(o3, i9);
                    o2 = ((api.I5.RootState$c) o2).a();
                    ((api.S2.SecurityCertificateViewModel$d$b$k) o0).$init(o1, i10, i11, o2);
                    block = 80; continue;
                case 54:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 55:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    o0 = ((api.J.HttpsFilteringState) httpsFilteringState).getCertificateInfo();
                    o0 = ((api.J.CertificateInfo) o0).g();
                    o0 = ((api.S2.SecurityCertificateViewModel) self).v(o0);
                    block = 80; continue;
                case 57:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 59; continue; }
                case 58:
                    o12 = api.S2.SecurityCertificateViewModel$F.$allocate();
                    o0 = o12;
                    o1 = rootState;
                    i2 = magiskVersion;
                    o3 = self;
                    i4 = httpsFilteringEnabled;
                    i5 = certificateInstalled;
                    ((api.S2.SecurityCertificateViewModel$F) o0).$init(o1, i2, o3, i4, i5);
                    o0 = api.S2.SecurityCertificateViewModel$G.$allocate();
                    ((api.S2.SecurityCertificateViewModel$G) o0).$init(rootState, i9, i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).x(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 59:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 60:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 62; continue; }
                case 61:
                    o0 = api.S2.SecurityCertificateViewModel$s.$allocate();
                    ((api.S2.SecurityCertificateViewModel$s) o0).$init(self, i10, i11);
                    o1 = api.S2.SecurityCertificateViewModel$A.$allocate();
                    ((api.S2.SecurityCertificateViewModel$A) o1).$init(i10, i11);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).y(httpsFilteringState, o0, o1);
                    block = 80; continue;
                case 62:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 70; continue; }
                case 63:
                    o0 = api.J.RootGeneration.Companion;
                    o4 = o7;
                    o4 = bridge.Runtime.cast(o4, api.I5.RootState$c.class);
                    o4 = ((api.I5.RootState$c) o4).a();
                    o9 = ((api.J.RootGeneration$a) o0).a(o4, i9);
                    o0 = api.S2.SecurityCertificateViewModel$e.a;
                    i4 = ((api.java.lang.Enum) o9).ordinal();
                    i0 = ((int[]) o0)[i4];
                    if (i0 == i3) { block = 69; continue; }
                case 64:
                    if (i0 == i2) { block = 68; continue; }
                case 65:
                    if (i0 != i1) { block = 67; continue; }
                case 66:
                    block = 68; continue;
                case 67:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 68:
                    o12 = api.S2.SecurityCertificateViewModel$D.$allocate();
                    o0 = o12;
                    o1 = o9;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$D) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$E.$allocate();
                    ((api.S2.SecurityCertificateViewModel$E) o0).$init(o9, i10, i11, rootState);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).y(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 69:
                    o12 = api.S2.SecurityCertificateViewModel$B.$allocate();
                    o0 = o12;
                    o1 = o9;
                    o2 = self;
                    i3 = httpsFilteringEnabled;
                    i4 = certificateInstalled;
                    o5 = rootState;
                    ((api.S2.SecurityCertificateViewModel$B) o0).$init(o1, o2, i3, i4, o5);
                    o0 = api.S2.SecurityCertificateViewModel$C.$allocate();
                    ((api.S2.SecurityCertificateViewModel$C) o0).$init(o9, i10, i11, rootState);
                    o0 = ((api.S2.SecurityCertificateViewModel) self).y(httpsFilteringState, o12, o0);
                    block = 80; continue;
                case 70:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 71:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 73; continue; }
                case 72:
                    o0 = api.S2.SecurityCertificateViewModel$d$a$b.$allocate();
                    ((api.S2.SecurityCertificateViewModel$d$a$b) o0).$init(i10, i11);
                    block = 80; continue;
                case 73:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 75; continue; }
                case 74:
                    o0 = api.S2.SecurityCertificateViewModel$d$b$i.$allocate();
                    o1 = api.J.RootGeneration.Companion;
                    o2 = o7;
                    o2 = bridge.Runtime.cast(o2, api.I5.RootState$c.class);
                    o3 = ((api.I5.RootState$c) o2).a();
                    o1 = ((api.J.RootGeneration$a) o1).a(o3, i9);
                    o2 = ((api.I5.RootState$c) o2).a();
                    ((api.S2.SecurityCertificateViewModel$d$b$i) o0).$init(o1, i10, i11, o2);
                    block = 80; continue;
                case 75:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 76:
                    i0 = (o7 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 78; continue; }
                case 77:
                    o0 = api.S2.SecurityCertificateViewModel$d$a$b.$allocate();
                    ((api.S2.SecurityCertificateViewModel$d$a$b) o0).$init(i10, i11);
                    block = 80; continue;
                case 78:
                    i0 = (o7 instanceof api.I5.RootState$c ? 1 : 0);
                    if (i0 == 0) { block = 81; continue; }
                case 79:
                    o0 = api.S2.SecurityCertificateViewModel$d$b$i.$allocate();
                    o1 = api.J.RootGeneration.Companion;
                    o2 = o7;
                    o2 = bridge.Runtime.cast(o2, api.I5.RootState$c.class);
                    o3 = ((api.I5.RootState$c) o2).a();
                    o1 = ((api.J.RootGeneration$a) o1).a(o3, i9);
                    o2 = ((api.I5.RootState$c) o2).a();
                    ((api.S2.SecurityCertificateViewModel$d$b$i) o0).$init(o1, i10, i11, o2);
                case 80:
                    return o0;
                case 81:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** o()Lg5/l; */
    public static Object getExportCertificateStateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).exportCertificateStateLiveData;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.S2.SecurityCertificateViewModel) self).bus;
        o1 = ((api.S2.SecurityCertificateViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        return;
    }

    /** p()Lg5/l; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).liveData;
        return o0;
    }

    /** q(LJ/i$c$b;)V */
    public static void q(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).exportCertificateStateLiveData;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(event);
        o0 = ((api.S2.SecurityCertificateViewModel) self).bus;
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        return;
    }

    /** r(LJ/i$c$a;)V */
    public static void r(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).exportCertificateStateLiveData;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(event);
        o0 = ((api.S2.SecurityCertificateViewModel) self).bus;
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$I.$allocate();
        ((api.S2.SecurityCertificateViewModel$I) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(LJ/q;Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object certificateType, Object onRemoved) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.Intrinsics.g(certificateType, o0);
        o0 = "onRemoved";
        api.kotlin.jvm.internal.Intrinsics.g(onRemoved, o0);
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$J.$allocate();
        ((api.S2.SecurityCertificateViewModel$J) o1).$init(onRemoved, self, certificateType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(Z)V */
    public static void u(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.SecurityCertificateViewModel) self).singleThread;
        o1 = api.S2.SecurityCertificateViewModel$K.$allocate();
        ((api.S2.SecurityCertificateViewModel$K) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v(LJ/c;)LS2/i$d; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.S2.SecurityCertificateViewModel.j;
        arg1 = ((api.java.lang.Enum) arg1).name();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Suspicious configuration was received with state =[";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).info(arg1);
        arg1 = ((api.S2.SecurityCertificateViewModel) self).httpsFilteringManager;
        arg1 = ((api.J.HttpsFilteringManager) arg1).B4();
        i0 = ((api.J.HttpsFilteringState) arg1).getHttpsFilteringEnabled();
        o1 = api.S2.SecurityCertificateViewModel$d$a$b.$allocate();
        iA1 = ((api.J.HttpsFilteringState) arg1).getCertificateInstalled();
        ((api.S2.SecurityCertificateViewModel$d$a$b) o1).$init(i0, iA1);
        return o1;
    }

    /** w(LJ/l;Lkotlin/jvm/functions/Function1;Lt7/a;)LS2/i$d; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.J.CertificateInfo) arg1).d();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                case 4:
                    return arg1;
            }
        }
    }

    /** x(LJ/l;Lkotlin/jvm/functions/Function2;Lt7/a;)LS2/i$d; */
    public static Object x(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.J.CertificateInfo) o0).f();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    arg1 = ((api.J.CertificateInfo) arg1).d();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                    return arg1;
                case 5:
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg2).invoke(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                    return arg1;
                case 6:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                    return arg1;
            }
        }
    }

    /** y(LJ/l;Lkotlin/jvm/functions/Function1;Lt7/a;)LS2/i$d; */
    public static Object y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.J.CertificateInfo) arg1).f();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.S2.SecurityCertificateViewModel$d.class);
                case 4:
                    return arg1;
            }
        }
    }
}
