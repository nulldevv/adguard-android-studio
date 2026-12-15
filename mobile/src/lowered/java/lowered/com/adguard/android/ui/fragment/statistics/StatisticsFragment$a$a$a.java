package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) */
public final class StatisticsFragment$a$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object e;
    /** LW2/b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) self).e;
        i1 = api.e.f.M;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a) self).i;
        o4 = "package_name";
        o3 = ((api.W2.AppStatisticsToShow) o3).d();
        ((api.android.os.BaseBundle) o2).putString(o4, o3);
        o3 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment.J(o0, i1, o2);
        return;
    }
}
