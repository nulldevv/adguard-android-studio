package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt (com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) */
public final class AboutAppFragment$a {
    public String versionTitle;
    public String appVersionToUpdate;
    /** Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "versionTitle";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "appVersionToUpdate";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) self).i = arg1;
        i2 = api.e.g.v2;
        o3 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a) o3).$init(arg1, arg2, arg3);
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$b.e;
        o6 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$c) o6).$init(arg2, arg3);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) self).versionTitle = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) self).appVersionToUpdate = arg3;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) arg1).appVersionToUpdate;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) arg1).versionTitle;
        return arg1;
    }
}
