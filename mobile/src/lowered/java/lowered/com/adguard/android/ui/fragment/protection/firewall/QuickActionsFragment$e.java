package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) */
public final class QuickActionsFragment$e {
    /** LI2/W$f; */
    public Object info;
    /** Landroid/graphics/drawable/Drawable; */
    public Object appIcon;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a; */
    public Object cardConfiguration;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;Landroid/graphics/drawable/Drawable;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "cardConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) self).j = arg1;
        i2 = api.e.g.Y3;
        o3 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) o3).$init(arg2, arg3, arg4, arg1);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$c) o6).$init(arg2, arg4);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) self).info = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) self).appIcon = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) self).cardConfiguration = arg4;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) arg1).cardConfiguration;
        return arg1;
    }

    /** j()LI2/W$f; */
    public static Object getInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) self).info;
        return o0;
    }
}
