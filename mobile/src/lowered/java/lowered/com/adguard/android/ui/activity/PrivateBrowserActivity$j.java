package lowered.com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt (com.adguard.android.ui.activity.PrivateBrowserActivity$j) */
public final class PrivateBrowserActivity$j {
    /** Lcom/adguard/android/ui/activity/PrivateBrowserActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.activity.PrivateBrowserActivity$j.e(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.PrivateBrowserActivity$j.d(arg1, arg2, arg3);
        return;
    }

    /** d(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$privateBrowserClearDataScreenPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).getVm();
        o1 = api.z.EventRefererPage.PrivateBrowserScreen;
        ((api.M5.TelemetryViewModel) o0).b(arg2, o1);
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.P(arg1, arg3);
        return;
    }

    /** e(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.N(arg1);
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$n.a;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                    api.com.adguard.android.ui.activity.PrivateBrowserActivity.S(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** c(LC4/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.z.EventRefererPage.PrivateBrowserClearDataScreen;
        i1 = api.e.g.K;
        i2 = 0;
        o2 = null;
        i3 = 2;
        api.C4.DefaultDialogPackager$b.E(arg1, i1, o2, i3, o2);
        o1 = ((api.C4.AbstractDialogPackager) arg1).v();
        i2 = api.e.l.Pz;
        ((api.i5.TextLambdaHolder) o1).h(i2);
        o1 = ((api.C4.AbstractDialogPackager) arg1).o();
        i2 = api.e.l.Oz;
        ((api.C4.MessageViewPackager$f) o1).g(i2);
        o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a.$allocate();
        o2 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) self).e;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j$a) o1).$init(o2, o0);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o1);
        o1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) self).e;
        o2 = api.N1.q.$allocate();
        ((api.N1.q) o2).$init(o1, o0);
        ((api.C4.AbstractDialogPackager) arg1).x(o2);
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) self).e;
        o1 = api.N1.r.$allocate();
        ((api.N1.r) o1).$init(o0);
        ((api.C4.AbstractDialogPackager) arg1).w(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
