package lowered.com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) */
public final class AppDetailsFragment$h$a$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment; */
    public Object e;
    /** LI2/i$e$b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;LI2/i$e$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) self).e;
        i1 = api.e.f.q5;
        o1 = new int[] {i1};
        i2 = api.e.f.j4;
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a) self).i;
        o5 = "package_name";
        o4 = ((api.I2.AppDetailsViewModel$e$b) o4).n();
        ((api.android.os.BaseBundle) o3).putString(o5, o4);
        o4 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.J(o0, o1, i2, o3);
        return;
    }
}
