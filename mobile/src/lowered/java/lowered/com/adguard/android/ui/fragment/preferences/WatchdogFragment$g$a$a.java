package lowered.com.adguard.android.ui.fragment.preferences;

/** WatchdogFragment.kt (com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a$a) */
public final class WatchdogFragment$g$a$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object e;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a$a) self).e;
        o1 = api.a5.Snack$h.$allocate();
        ((api.a5.Snack$h) o1).$init(o0);
        i0 = api.e.l.Gs;
        ((api.a5.AbstractSnackBuilder) o1).r(i0);
        return;
    }
}
