package lowered.com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) */
public final class SubdomainStatisticsFragment$q {
    /** Lcom/adguard/android/storage/DatePeriod; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment; */
    public Object i;
    public String j;
    public String k;
    public String l;

    /** <init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC4/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = "$this$singleChoiceDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.EA;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.C4.AbstractDialogPackager) arg1).o();
        i1 = api.e.l.FA;
        ((api.C4.MessageViewPackager$f) o0).g(i1);
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).l;
        o2 = o0;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a) o2).$init(o3, o4, o5, o6, o7);
        ((api.C4.SingleChoiceDialogPackager$k) arg1).A(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SingleChoiceDialogPackager$k.class);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
