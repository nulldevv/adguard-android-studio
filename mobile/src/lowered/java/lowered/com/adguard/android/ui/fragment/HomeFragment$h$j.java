package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h$j) */
public final class HomeFragment$h$j {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA1 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.z.EventName.EnableTrackingProtectionClick;
                    block = 3; continue;
                case 2:
                    o1 = api.z.EventName.DisableTrackingProtectionClick;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) o2).f0();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    i0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).i;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    ((api.I2.HomeViewModel) o0).I0(arg1);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).j;
                    oA1 = api.com.adguard.android.ui.fragment.HomeFragment$h.j(oA1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) oA1).setChecked(i0);
                    o1 = api.g5.Navigation.a;
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e;
                    o2 = ((api.androidx.fragment.app.Fragment) oA1).getContext();
                    oA1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) oA1).$init();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) o0).f0();
                    o4 = api.x3.BundleExtensions.i(oA1, o0);
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.PromoActivity.class;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                case 6:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
