package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$b) */
public final class HomeFragment$i$b {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    oA1 = api.com.adguard.android.ui.fragment.HomeFragment.K(oA1);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).i;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.i(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.J5.StateBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.HomeFragment$l.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = api.z.EventName.PauseCancelClick;
                    block = 7; continue;
                case 6:
                    o0 = api.z.EventName.ProtectionEnableClick;
                case 7:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) o1).f0();
                    ((api.M5.TelemetryViewModel) oA1).a(o0, o1);
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    oA1 = api.com.adguard.android.ui.fragment.HomeFragment.K(oA1);
                    ((api.I2.HomeViewModel) oA1).L0();
                    block = 9; continue;
                case 8:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    oA1 = api.com.adguard.android.ui.fragment.HomeFragment.K(oA1);
                    o0 = api.z.EventName.ProtectionDisableClick;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) o1).f0();
                    ((api.M5.TelemetryViewModel) oA1).a(o0, o1);
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).e;
                    oA1 = api.com.adguard.android.ui.fragment.HomeFragment.K(oA1);
                    ((api.I2.HomeViewModel) oA1).M0();
                case 9:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
