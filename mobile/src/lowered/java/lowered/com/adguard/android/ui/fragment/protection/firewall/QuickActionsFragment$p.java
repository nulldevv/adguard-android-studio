package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) */
public final class QuickActionsFragment$p {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) self).e;
        i1 = api.e.f.L4;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) o3).T();
        o2 = api.x3.BundleExtensions.i(o2, o3);
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.K(o0, i1, o2);
        return;
    }
}
