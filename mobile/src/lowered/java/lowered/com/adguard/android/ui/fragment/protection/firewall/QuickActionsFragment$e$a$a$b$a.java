package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) */
public final class QuickActionsFragment$e$a$a$b$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object e;
    /** LI2/W$f; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) self).e;
        i1 = api.e.f.O4;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a) self).i;
        o3 = ((api.I2.QuickActionsViewModel$f) o3).getActivity();
        i3 = ((api.H.NetworkActivityEvent) o3).b();
        o4 = "app_uid_key";
        ((api.android.os.BaseBundle) o2).putInt(o4, i3);
        o3 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.K(o0, i1, o2);
        return;
    }
}
