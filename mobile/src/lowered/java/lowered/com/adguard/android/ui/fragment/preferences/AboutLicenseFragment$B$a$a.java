package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) */
public final class AboutLicenseFragment$B$a$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment; */
    public Object e;
    /** Lz/e; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$resetLicenseDialogPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.Y(arg1);
        arg4 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(arg1);
        ((api.I2.AboutLicenseViewModel) arg4).t();
        arg1 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(arg1);
        arg4 = api.z.EventName.ResetLicenseDialogClick;
        ((api.M5.TelemetryViewModel) arg1).a(arg4, arg2);
        ((api.y4.DialogInterface) arg3).dismiss();
        return;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$negative";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.t;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) self).i;
        o2 = api.W1.l.$allocate();
        ((api.W1.l) o2).$init(o0, o1);
        ((api.D4.Buttons$e) arg1).e(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
