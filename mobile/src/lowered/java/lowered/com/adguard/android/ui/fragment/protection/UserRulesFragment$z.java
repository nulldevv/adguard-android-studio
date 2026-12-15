package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$z) */
public final class UserRulesFragment$z {
    /** Landroid/app/Activity; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object i;

    /** <init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) self).e;
        i2 = api.e.f.f5;
        o3 = new int[] {i2};
        i4 = api.e.f.w5;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) o5).m0();
        o5 = api.x3.BundleExtensions.i(o2, o5);
        o2 = api.com.adguard.android.ui.activity.MainActivity.class;
        ((api.g5.Navigation) o0).A(o1, o2, o3, i4, o5);
        return;
    }
}
