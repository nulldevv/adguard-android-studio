package lowered.d1;

/** d1.d$a */
public final class d$a {
    /** Ld1/d$a; */
    public static Object a;
    /** Lcom/adguard/android/storage/DatePeriod; */
    public static Object b;
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object c;
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object d;
    /** Lcom/adguard/android/storage/PromoNotification; */
    public static Object e;
    /** Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object f;
    /** Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    /** Ljava/util/List; */
    public static Object m;
    /** Ljava/util/Set; */
    public static Object n;
    public static boolean o;
    public static String p;
    public static boolean q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.d1.d$a.$allocate();
        ((api.d1.d$a) o0).$init();
        api.d1.d$a.a = o0;
        o0 = api.com.adguard.android.storage.DatePeriod.AllTime;
        api.d1.d$a.b = o0;
        o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Any;
        api.d1.d$a.c = o0;
        o0 = api.com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.MostBlocked;
        api.d1.d$a.d = o0;
        o0 = api.com.adguard.android.storage.PromoNotification.FirstDay;
        api.d1.d$a.e = o0;
        o0 = api.com.adguard.android.storage.LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;
        api.d1.d$a.f = o0;
        o0 = api.com.adguard.android.storage.TrialExpirationPeriod.ThreeDaysBeforeExpiration;
        api.d1.d$a.g = o0;
        i0 = 1;
        api.d1.d$a.j = i0;
        api.d1.d$a.k = i0;
        api.d1.d$a.l = i0;
        o1 = api.n6.q.m();
        api.d1.d$a.m = o1;
        o1 = api.n6.V.d();
        api.d1.d$a.n = o1;
        o1 = "4.0";
        api.d1.d$a.p = o1;
        api.d1.d$a.q = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lcom/adguard/android/storage/DatePeriod; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.b;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.d$a.o;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.d$a.j;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.d$a.h;
        return i0;
    }

    /** e()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.d;
        return o0;
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.m;
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.d$a.i;
        return i0;
    }

    /** h()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.c;
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.d$a.l;
        return i0;
    }

    /** j()Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.f;
        return o0;
    }

    /** k()Lcom/adguard/android/storage/PromoNotification; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.e;
        return o0;
    }

    /** l()Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.g;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.d$a.p;
        return o0;
    }
}
