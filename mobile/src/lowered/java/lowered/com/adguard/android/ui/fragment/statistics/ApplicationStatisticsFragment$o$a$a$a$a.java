package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) */
public final class ApplicationStatisticsFragment$o$a$a$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object e;
    public int i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) self).e;
        i1 = api.e.f.l4;
        o1 = new int[] {i1};
        i2 = api.e.f.m4;
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        i4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a) self).i;
        o5 = "uid";
        ((api.android.os.BaseBundle) o3).putInt(o5, i4);
        o4 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.J(o0, o1, i2, o3);
        return;
    }
}
