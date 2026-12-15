package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h$i) */
public final class HomeFragment$h$i {
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object e;
    /** LI2/G$n; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment$h;LI2/G$n;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).i;
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$h.f(o0);
                    api.com.adguard.android.ui.fragment.HomeFragment$h.l(o0, arg1, o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).j;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.z.EventName.EnableAnnoyanceBlockingClick;
                    block = 3; continue;
                case 2:
                    oA1 = api.z.EventName.DisableAnnoyanceBlockingClick;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) o1).f0();
                    ((api.M5.TelemetryViewModel) o0).a(oA1, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
