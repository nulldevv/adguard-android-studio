package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h$c) */
public final class HomeFragment$h$c {
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment$h;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) self).e;
        i1 = api.e.f.k5;
        i2 = api.e.f.c4;
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment) o4).f0();
        o3 = api.x3.BundleExtensions.i(o3, o4);
        api.com.adguard.android.ui.fragment.HomeFragment$h.k(o0, i1, i2, o3);
        return;
    }
}
