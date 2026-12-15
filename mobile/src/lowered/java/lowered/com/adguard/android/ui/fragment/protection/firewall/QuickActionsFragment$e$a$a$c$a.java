package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) */
public final class QuickActionsFragment$e$a$a$c$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object e;
    /** LI2/W$f; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).e;
        i1 = api.e.f.l4;
        o1 = new int[] {i1};
        i2 = api.e.f.m4;
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a) self).e;
        o4 = ((api.I2.QuickActionsViewModel$f) o4).getActivity();
        i4 = ((api.H.NetworkActivityEvent) o4).b();
        o6 = "uid";
        ((api.android.os.BaseBundle) o3).putInt(o6, i4);
        o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) o5).T();
        api.x3.BundleExtensions.i(o3, o4);
        o4 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.L(o0, o1, i2, o3);
        return;
    }
}
