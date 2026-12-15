package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsSaveCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) */
public final class HttpsSaveCAFragment$g$b$b {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment; */
    public Object e;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroidx/fragment/app/FragmentActivity;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroidx/fragment/app/FragmentActivity;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        arg4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.G(arg1);
        o0 = api.z.EventName.NextFilteringIsSafeClick;
        o1 = api.z.EventRefererPage.HttpsFilteringIsSafeScreen;
        ((api.M5.TelemetryViewModel) arg4).a(o0, o1);
        arg1 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.G(arg1);
        ((api.I2.HttpsSaveCaViewModel) arg1).f();
        ((api.y4.DialogInterface) arg3).dismiss();
        ((api.android.app.Activity) arg2).finish();
        return;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$neutral";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.Mc;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) self).i;
        o2 = api.R1.j.$allocate();
        ((api.R1.j) o2).$init(o0, o1);
        ((api.D4.Buttons$e) arg1).e(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
