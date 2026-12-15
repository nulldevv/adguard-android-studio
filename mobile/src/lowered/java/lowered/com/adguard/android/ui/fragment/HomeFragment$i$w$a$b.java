package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) */
public final class HomeFragment$i$w$a$b {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/management/protection/PauseDuration;Ly4/b;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "duration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b$a.a;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 5; continue; }
                case 2:
                    i2 = 3;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = api.z.EventName.PauseDuration5mClick;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o1 = api.z.EventName.PauseDuration2mClick;
                    block = 7; continue;
                case 6:
                    o1 = api.z.EventName.PauseDuration30sClick;
                case 7:
                    o2 = api.z.EventRefererPage.PauseDurationModal;
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    ((api.I2.HomeViewModel) o0).G0(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    ((api.I2.HomeViewModel) arg1).k0();
                    ((api.y4.DialogInterface) arg2).dismiss();
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.protection.PauseDuration.class);
        arg2 = bridge.Runtime.cast(arg2, api.y4.Dialog$b.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$w$a$b) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
