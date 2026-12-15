package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$a) */
public final class RequestDetailsFragment$E$a {
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.K(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).e();
                    return;
            }
        }
    }
}
