package lowered.com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) */
public final class DeveloperToolsFragment$B {
    /** Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) self).e;
        i1 = api.e.f.B5;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = "user_filter_mode";
        o4 = api.X2.UserFilterType.HttpsFilter;
        ((api.android.os.Bundle) o2).putSerializable(o3, o4);
        o3 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.H(o0, i1, o2);
        return;
    }
}
