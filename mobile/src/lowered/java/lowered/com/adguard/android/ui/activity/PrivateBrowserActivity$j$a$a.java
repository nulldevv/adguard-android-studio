package lowered.com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt (com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) */
public final class PrivateBrowserActivity$j$a$a {
    /** Lcom/adguard/android/ui/activity/PrivateBrowserActivity; */
    public Object e;
    /** Lz/e; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$privateBrowserClearDataScreenPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "progress";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.R(arg1, arg3);
        ((api.D4.DialogProgressAnimation$j) arg4).start();
        arg3 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).getVm();
        arg4 = api.z.EventName.BrowserClearDataClick;
        ((api.M5.TelemetryViewModel) arg3).a(arg4, arg2);
        arg1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).U();
        return;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$negative";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.Mz;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.D4.Buttons$e) arg1).c();
        i1 = api.e.l.Nz;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) self).e;
        o1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) self).i;
        o2 = api.N1.s.$allocate();
        ((api.N1.s) o2).$init(o0, o1);
        ((api.D4.Buttons$e) arg1).e(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
