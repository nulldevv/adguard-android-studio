package lowered.I2;

/** ImportSettingsByLinkViewModel.kt (I2.L) */
public final class ImportSettingsByLinkViewModel {
    /** Lm0/b; */
    public Object importSettingsManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lg5/l; */
    public Object liveData;
    /** Lm3/L; */
    public Object singleThread;
    /** LC5/b; */
    public Object configurationHolder;

    /** <init>(Lm0/b;Lp0/a;LJ/i;Lm3/N;)V */
    public static void initialize(Object self, Object importSettingsManager, Object localizationManager, Object httpsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "importSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(importSettingsManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.ImportSettingsByLinkViewModel) self).importSettingsManager = importSettingsManager;
        ((api.I2.ImportSettingsByLinkViewModel) self).localizationManager = localizationManager;
        ((api.I2.ImportSettingsByLinkViewModel) self).httpsFilteringManager = httpsFilteringManager;
        importSettingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) importSettingsManager).$init();
        ((api.I2.ImportSettingsByLinkViewModel) self).liveData = importSettingsManager;
        importSettingsManager = "import-settings-by-link-vm";
        importSettingsManager = ((api.m3.Threading) threading).b(importSettingsManager);
        ((api.I2.ImportSettingsByLinkViewModel) self).singleThread = importSettingsManager;
        importSettingsManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        localizationManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) importSettingsManager).$init(localizationManager, iA3, localizationManager);
        ((api.I2.ImportSettingsByLinkViewModel) self).configurationHolder = importSettingsManager;
        return;
    }

    /** a(LI2/L;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.ImportSettingsByLinkViewModel) arg1).g();
        return iA0;
    }

    /** b(LI2/L;)LC5/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.ImportSettingsByLinkViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** c(LI2/L;)Lm0/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.ImportSettingsByLinkViewModel) arg1).importSettingsManager;
        return arg1;
    }

    /** d(LI2/L;LI2/L$f;Lm0/a;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.I2.ImportSettingsByLinkViewModel) arg1).k(arg2, arg3);
        return;
    }

    /** i(Ljava/util/Collection;)Ljava/util/List; */
    public static Object i(Object self, Object filters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(filters, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    filters = ((api.java.lang.Iterable) filters).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) filters).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) filters).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    o2 = ((api.I2.ImportSettingsByLinkViewModel) self).localizationManager;
                    i3 = ((api.p1.FilterWithMeta) o1).b();
                    o2 = ((api.p0.LocalizationManager) o2).P0(i3);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.q1.LocalizationInfo) o2).b();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.p1.FilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o1).getName();
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** e(Lm0/a;)V */
    public static void e(Object self, Object dataToImport) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dataToImport";
        api.kotlin.jvm.internal.Intrinsics.g(dataToImport, o0);
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).singleThread;
        o1 = api.I2.ImportSettingsByLinkViewModel$g.$allocate();
        ((api.I2.ImportSettingsByLinkViewModel$g) o1).$init(dataToImport, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).singleThread;
        o1 = api.I2.ImportSettingsByLinkViewModel$h.$allocate();
        ((api.I2.ImportSettingsByLinkViewModel$h) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).httpsFilteringManager;
        o0 = ((api.J.HttpsFilteringManager) o0).B4();
        i0 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
        return i0;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).singleThread;
        o1 = api.I2.ImportSettingsByLinkViewModel$i.$allocate();
        ((api.I2.ImportSettingsByLinkViewModel$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j()Lg5/l; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).liveData;
        return o0;
    }

    /** k(LI2/L$f;Lm0/a;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).l();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$g.$allocate();
                    o3 = ((api.I2.ImportSettingsByLinkViewModel) self).i(o0);
                    ((api.I2.ImportSettingsByLinkViewModel$d$g) o2).$init(o0, o3);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).E(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).f();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$e.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$e) o2).$init(o0);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).C(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).w();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$z.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$z) o2).$init(i0);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).X(o2);
                    o0 = ((api.m0.DataToImport) arg2).a();
                    o0 = ((api.y.DnsSettingsFromLink) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$n.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$n) o2).$init(o0);
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).L(o2);
                    o0 = ((api.m0.DataToImport) arg2).a();
                    o0 = ((api.y.DnsSettingsFromLink) o0).b();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$k.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$k) o2).$init(o0);
                    block = 15; continue;
                case 14:
                    o2 = o1;
                case 15:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).I(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).e();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$d.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$d) o2).$init(i0);
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).B(o2);
                    o0 = ((api.m0.DataToImport) arg2).a();
                    o0 = ((api.y.DnsSettingsFromLink) o0).e();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    l2 = ((api.java.lang.Number) o0).longValue();
                    o0 = api.I2.ImportSettingsByLinkViewModel$d$m.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$m) o0).$init(l2);
                    block = 21; continue;
                case 20:
                    o0 = o1;
                case 21:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).K(o0);
                    o0 = ((api.m0.DataToImport) arg2).a();
                    o0 = ((api.y.DnsSettingsFromLink) o0).f();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$j.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$j) o2).$init(o0);
                    block = 24; continue;
                case 23:
                    o2 = o1;
                case 24:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).H(o2);
                    o0 = ((api.m0.DataToImport) arg2).a();
                    o0 = ((api.y.DnsSettingsFromLink) o0).c();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$l.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$l) o2).$init(i0);
                    block = 27; continue;
                case 26:
                    o2 = o1;
                case 27:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).J(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).r();
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$v.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$v) o2).$init(i0);
                    block = 30; continue;
                case 29:
                    o2 = o1;
                case 30:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).T(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).p();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$s.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$s) o2).$init(i0);
                    block = 33; continue;
                case 32:
                    o2 = o1;
                case 33:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).Q(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).v();
                    if (o0 == null) { block = 35; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$y.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$y) o2).$init(i0);
                    block = 36; continue;
                case 35:
                    o2 = o1;
                case 36:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).W(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).s();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$w.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$w) o2).$init(i0);
                    block = 39; continue;
                case 38:
                    o2 = o1;
                case 39:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).U(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).k();
                    if (o0 == null) { block = 41; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$i.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$i) o2).$init(i0);
                    block = 42; continue;
                case 41:
                    o2 = o1;
                case 42:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).G(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).m();
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$p.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$p) o2).$init(i0);
                    block = 45; continue;
                case 44:
                    o2 = o1;
                case 45:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).N(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).j();
                    if (o0 == null) { block = 47; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$h.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$h) o2).$init(i0);
                    block = 48; continue;
                case 47:
                    o2 = o1;
                case 48:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).F(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).y();
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$A.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$A) o2).$init(i0);
                    block = 51; continue;
                case 50:
                    o2 = o1;
                case 51:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).Y(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).d();
                    if (o0 == null) { block = 53; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$c.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$c) o2).$init(i0);
                    block = 54; continue;
                case 53:
                    o2 = o1;
                case 54:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).A(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).b();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$b.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$b) o2).$init(i0);
                    block = 57; continue;
                case 56:
                    o2 = o1;
                case 57:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).z(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).a();
                    if (o0 == null) { block = 59; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$a.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$a) o2).$init(i0);
                    block = 60; continue;
                case 59:
                    o2 = o1;
                case 60:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).y(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).o();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$r.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$r) o2).$init(i0);
                    block = 63; continue;
                case 62:
                    o2 = o1;
                case 63:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).P(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).h();
                    if (o0 == null) { block = 65; continue; }
                case 64:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$f.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$f) o2).$init(o0);
                    block = 66; continue;
                case 65:
                    o2 = o1;
                case 66:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).D(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).q();
                    if (o0 == null) { block = 68; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$t.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$t) o2).$init(i0);
                    block = 69; continue;
                case 68:
                    o2 = o1;
                case 69:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).R(o2);
                    o0 = ((api.m0.DataToImport) arg2).c();
                    o0 = ((api.D.FilteringSettingsFromLink) o0).n();
                    if (o0 == null) { block = 71; continue; }
                case 70:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$q.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$q) o2).$init(i0);
                    block = 72; continue;
                case 71:
                    o2 = o1;
                case 72:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).O(o2);
                    o0 = ((api.m0.DataToImport) arg2).b();
                    o0 = ((api.C.ExtensionsSettingsFromLink) o0).b();
                    if (o0 == null) { block = 74; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$o.$allocate();
                    o3 = ((api.m0.DataToImport) arg2).b();
                    o3 = ((api.C.ExtensionsSettingsFromLink) o3).a();
                    ((api.I2.ImportSettingsByLinkViewModel$d$o) o2).$init(i0, o3);
                    block = 75; continue;
                case 74:
                    o2 = o1;
                case 75:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).M(o2);
                    o0 = ((api.m0.DataToImport) arg2).e();
                    o0 = ((api.Y0.ProtectionSettingsFromLink) o0).b();
                    if (o0 == null) { block = 77; continue; }
                case 76:
                    o2 = api.I2.ImportSettingsByLinkViewModel$d$x.$allocate();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.I2.ImportSettingsByLinkViewModel$d$x) o2).$init(o0);
                    block = 78; continue;
                case 77:
                    o2 = o1;
                case 78:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).V(o2);
                    arg2 = ((api.m0.DataToImport) arg2).d();
                    arg2 = ((api.J.HttpsFilteringSettingsFromLink) arg2).a();
                    if (arg2 == null) { block = 80; continue; }
                case 79:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    o1 = api.I2.ImportSettingsByLinkViewModel$d$u.$allocate();
                    ((api.I2.ImportSettingsByLinkViewModel$d$u) o1).$init(iA2);
                case 80:
                    ((api.I2.ImportSettingsByLinkViewModel$f) arg1).S(o1);
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ImportSettingsByLinkViewModel) self).singleThread;
        o1 = api.I2.ImportSettingsByLinkViewModel$j.$allocate();
        ((api.I2.ImportSettingsByLinkViewModel$j) o1).$init(params, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
