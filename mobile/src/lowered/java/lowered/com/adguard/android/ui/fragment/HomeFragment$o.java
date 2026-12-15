package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$o) */
public final class HomeFragment$o {
    /** Landroid/view/View; */
    public Object e;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.HomeFragment$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$o) self).e;
        o1 = api.a5.Snack$h.$allocate();
        ((api.a5.Snack$h) o1).$init(o0);
        i0 = api.e.l.ac;
        o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        ((api.a5.AbstractSnackBuilder) o0).y();
        return;
    }
}
