package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) */
public final class UserRulesFragment$A$c$a {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** LX2/a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) self).e;
        i1 = api.e.f.E0;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a) self).i;
        o4 = "user_filter_mode";
        ((api.android.os.Bundle) o2).putSerializable(o4, o3);
        o3 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment.O(o0, i1, o2);
        return;
    }
}
