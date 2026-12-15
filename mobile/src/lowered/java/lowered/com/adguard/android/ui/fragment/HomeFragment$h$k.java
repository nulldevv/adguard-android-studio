package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h$k) */
public final class HomeFragment$h$k {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** LI2/G$n; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$n;Lcom/adguard/android/ui/fragment/HomeFragment$h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.z.EventName.EnableFirewallClick;
                    block = 3; continue;
                case 2:
                    o1 = api.z.EventName.DisableFirewallClick;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) o2).f0();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).i;
                    i0 = ((api.I2.HomeViewModel$n) o0).p();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    ((api.I2.HomeViewModel) o0).B0(arg1);
                    block = 7; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).j;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h.h(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) o0).setChecked(i1);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).j;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).i;
                    o0 = ((api.I2.HomeViewModel$n) o0).l();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).j;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$h.h(o1);
                    api.com.adguard.android.ui.fragment.HomeFragment$h.m(oA1, o0, o1);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
