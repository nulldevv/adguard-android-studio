package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$d) */
public final class UserRulesFragment$d {
    /** LX2/c$d; */
    public Object configuration;
    public String rule;
    public boolean enabled;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).j = arg1;
        i2 = api.e.g.N4;
        o3 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a) o3).$init(arg3, arg4, arg2, arg1);
        o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$b) o5).$init(arg3);
        o6 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d$c) o6).$init(arg3, arg4, arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$z) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).configuration = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).rule = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).enabled = arg4;
        return;
    }

    /** i()LX2/c$d; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).configuration;
        return o0;
    }

    /** j()Z */
    public static int getEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).enabled;
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object getRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) self).rule;
        return o0;
    }
}
