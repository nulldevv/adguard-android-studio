package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$g$a) */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$g$a {
    /** Landroid/view/View; */
    public Object e;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$g$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$g$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.a5.Snack$h.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$g$a) self).e;
        ((api.a5.Snack$h) o0).$init(o1);
        i1 = api.e.l.Yo;
        o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        i1 = 0;
        o1 = null;
        o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        ((api.a5.AbstractSnackBuilder) o0).y();
        return;
    }
}
