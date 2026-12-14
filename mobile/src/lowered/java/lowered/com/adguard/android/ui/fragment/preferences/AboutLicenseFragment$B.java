package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B */
public final class AboutLicenseFragment$B {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$resetLicenseDialogPage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        arg3 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).t0();
        ((api.M5.a) arg3).b(arg2, arg1);
        return;
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.z.e.ResetLicenseDialog;
        o1 = ((api.C4.a) arg1).v();
        i2 = api.e.l.v;
        ((api.i5.d) o1).h(i2);
        o1 = ((api.C4.a) arg1).o();
        i2 = api.e.l.u;
        ((api.C4.f) o1).g(i2);
        o1 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B) self).e;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a) o1).$init(o2, o0);
        ((api.C4.b) arg1).A(o1);
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B) self).e;
        o2 = api.W1.k.$allocate();
        ((api.W1.k) o2).$init(o1, o0);
        ((api.C4.a) arg1).x(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
