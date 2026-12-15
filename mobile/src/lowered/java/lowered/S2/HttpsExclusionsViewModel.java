package lowered.S2;

/** HttpsExclusionsViewModel.kt (S2.a) */
public final class HttpsExclusionsViewModel {
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(LJ/i;Lm3/N;)V */
    public static void initialize(Object self, Object httpsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager = httpsFilteringManager;
        httpsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) httpsFilteringManager).$init();
        ((api.S2.HttpsExclusionsViewModel) self).configurationLiveData = httpsFilteringManager;
        httpsFilteringManager = api.C5.OptionalHolder.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.OptionalHolder) httpsFilteringManager).$init(o0, i1, o0);
        ((api.S2.HttpsExclusionsViewModel) self).configurationHolder = httpsFilteringManager;
        httpsFilteringManager = "https-exclusions";
        httpsFilteringManager = ((api.m3.Threading) threading).b(httpsFilteringManager);
        ((api.S2.HttpsExclusionsViewModel) self).singleThread = httpsFilteringManager;
        return;
    }

    /** a(LS2/a;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.S2.HttpsExclusionsViewModel) arg1).m(arg2);
        return;
    }

    /** b(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)V */
    public static void b(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$d.$allocate();
        ((api.S2.HttpsExclusionsViewModel$d) o1).$init(self, mode, rule);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** c(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V */
    public static void c(Object self, Object mode, Object rule, int index) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$e.$allocate();
        ((api.S2.HttpsExclusionsViewModel$e) o1).$init(self, mode, rule, index);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object self, Object domain) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.lang.CharSequence) domain).length();
                    i4 = 36;
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.CharSequence) domain).charAt(i1);
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = 1;
                    if (i2 <= i1) { block = 7; continue; }
                case 6:
                    block = 16; continue;
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.android.util.Patterns.DOMAIN_NAME;
                    domain = ((api.java.util.regex.Pattern) o0).matcher(domain);
                    i0 = ((api.java.util.regex.Matcher) domain).matches();
                    block = 16; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    o5 = api.N8.o.X0(domain, i4, o2, i3, o2);
                    domain = api.N8.o.P0(domain, i4, o2, i3, o2);
                    o4 = api.android.util.Patterns.DOMAIN_NAME;
                    o4 = ((api.java.util.regex.Pattern) o4).matcher(o5);
                    i4 = ((api.java.util.regex.Matcher) o4).matches();
                    o5 = "app=";
                    i5 = api.N8.o.K(domain, o5, i0, i3, o2);
                    if (i5 == 0) { block = 12; continue; }
                case 10:
                    i5 = 44;
                    iA1 = api.N8.o.O(domain, i5, i0, i3, o2);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = i1;
                    block = 13; continue;
                case 12:
                    iA1 = i0;
                case 13:
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
            }
        }
    }

    /** e(Lcom/adguard/android/management/https/HttpsFilteringMode;)LS2/a$a; */
    public static Object e(Object self, Object mode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    o0 = ((api.J.HttpsFilteringManager) o0).B4();
                    i5 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringEnabled();
                    i6 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
                    o0 = api.S2.HttpsExclusionsViewModel$c.a;
                    i1 = ((api.java.lang.Enum) mode).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 7; continue; }
                case 1:
                    i3 = 2;
                    if (i0 != i3) { block = 6; continue; }
                case 2:
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
                    o3 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    o3 = ((api.J.HttpsFilteringManager) o3).a8();
                    o3 = ((api.S2.HttpsExclusionsViewModel) self).i(o3, mode);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    o7 = api.X4.ViewColorStrategyExtensions.j(i1);
                    mode = api.S2.HttpsExclusionsViewModel$a.$allocate();
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = mode;
                    o2 = o0;
                    ((api.S2.HttpsExclusionsViewModel$a) o1).$init(o2, o3, o4, i5, i6, o7, i8, o9);
                    block = 11; continue;
                case 6:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 7:
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    o3 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    o3 = ((api.J.HttpsFilteringManager) o3).eb();
                    o4 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    o4 = ((api.J.HttpsFilteringManager) o4).w2();
                    o4 = api.f7.q.d1(o4);
                    o3 = api.f7.q.D0(o3, o4);
                    o3 = ((api.S2.HttpsExclusionsViewModel) self).i(o3, mode);
                    o4 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    o4 = ((api.J.HttpsFilteringManager) o4).E();
                    o4 = ((api.S2.HttpsExclusionsViewModel) self).i(o4, mode);
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    o7 = api.X4.ViewColorStrategyExtensions.j(i1);
                    mode = api.S2.HttpsExclusionsViewModel$a.$allocate();
                    o1 = mode;
                    o2 = o0;
                    ((api.S2.HttpsExclusionsViewModel$a) o1).$init(o2, o3, o4, i5, i6, o7);
                case 11:
                    return mode;
            }
        }
    }

    /** f(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V */
    public static void f(Object self, Object mode, Object oldRule, Object newRule, int includeSubdomains) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "oldRule";
        api.kotlin.jvm.internal.Intrinsics.g(oldRule, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.Intrinsics.g(newRule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o7 = api.S2.HttpsExclusionsViewModel$f.$allocate();
        o1 = o7;
        o2 = self;
        o3 = mode;
        o4 = oldRule;
        o5 = newRule;
        i6 = includeSubdomains;
        ((api.S2.HttpsExclusionsViewModel$f) o1).$init(o2, o3, o4, o5, i6);
        ((api.m3.WorkExecutor$P) o0).d(o7);
        return;
    }

    /** g()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel) self).configurationLiveData;
        return o0;
    }

    /** h()LJ/i; */
    public static Object getHttpsFilteringManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
        return o0;
    }

    /** i(Ljava/util/List;Lcom/adguard/android/management/https/HttpsFilteringMode;)Ljava/util/List; */
    public static Object i(Object self, Object rules, Object mode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(rules, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    rules = ((api.java.lang.Iterable) rules).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) rules).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) rules).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.S2.HttpsExclusionsViewModel$b.$allocate();
                    o3 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    i3 = ((api.J.HttpsFilteringManager) o3).H4(mode, o1);
                    o4 = ((api.S2.HttpsExclusionsViewModel) self).httpsFilteringManager;
                    i4 = ((api.J.HttpsFilteringManager) o4).Ua(mode, o1);
                    i4 = i4 ^ 1;
                    ((api.S2.HttpsExclusionsViewModel$b) o2).$init(o1, i3, i4);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** j(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int j(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$g.$allocate();
        ((api.S2.HttpsExclusionsViewModel$g) o1).$init(self, mode, rule);
        mode = api.m3.WorkExecutor$Q.a(o0, o1);
        mode = ((api.m3.Future) mode).c();
        mode = bridge.Runtime.cast(mode, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) mode).booleanValue();
        return iA1;
    }

    /** k(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int k(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$h.$allocate();
        ((api.S2.HttpsExclusionsViewModel$h) o1).$init(self, mode, rule);
        mode = api.m3.WorkExecutor$Q.a(o0, o1);
        mode = ((api.m3.Future) mode).c();
        mode = bridge.Runtime.cast(mode, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) mode).booleanValue();
        return iA1;
    }

    /** l(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void l(Object self, Object mode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$i.$allocate();
        ((api.S2.HttpsExclusionsViewModel$i) o1).$init(self, mode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void m(Object self, Object mode) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel) self).configurationHolder;
        mode = ((api.S2.HttpsExclusionsViewModel) self).e(mode);
        ((api.C5.OptionalHolder) o0).e(mode);
        mode = ((api.S2.HttpsExclusionsViewModel) self).configurationLiveData;
        o0 = ((api.S2.HttpsExclusionsViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) mode).postValue(o0);
        return;
    }

    /** n(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I */
    public static int n(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$j.$allocate();
        ((api.S2.HttpsExclusionsViewModel$j) o1).$init(self, mode, rule);
        mode = api.m3.WorkExecutor$Q.a(o0, o1);
        mode = ((api.m3.Future) mode).c();
        mode = bridge.Runtime.cast(mode, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) mode).intValue();
        return iA1;
    }

    /** o(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void o(Object self, Object mode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$k.$allocate();
        ((api.S2.HttpsExclusionsViewModel$k) o1).$init(self, mode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(ZLcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void p(Object self, int enabled, Object mode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$l.$allocate();
        ((api.S2.HttpsExclusionsViewModel$l) o1).$init(self, enabled, mode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void q(Object self, Object httpsFilteringMode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "httpsFilteringMode";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringMode, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$m.$allocate();
        ((api.S2.HttpsExclusionsViewModel$m) o1).$init(self, httpsFilteringMode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void r(Object self, Object mode, Object rule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$n.$allocate();
        ((api.S2.HttpsExclusionsViewModel$n) o1).$init(self, mode, rule, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void s(Object self, Object mode, Object rule, int excludeSubdomains) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.S2.HttpsExclusionsViewModel) self).singleThread;
        o1 = api.S2.HttpsExclusionsViewModel$o.$allocate();
        ((api.S2.HttpsExclusionsViewModel$o) o1).$init(self, mode, rule, excludeSubdomains);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
