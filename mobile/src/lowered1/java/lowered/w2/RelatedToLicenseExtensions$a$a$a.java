package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$a$a$a) */
public final class RelatedToLicenseExtensions$a$a$a {
    /** LM5/a; */
    public Object e;
    /** Lz/e; */
    public Object i;
    /** Lz/e; */
    public Object j;
    public int k;
    /** Lt7/a; */
    public Object l;
    /** Landroid/app/Activity; */
    public Object m;
    public String n;

    /** <init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).e = arg1;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).i = arg2;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).j = arg3;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).k = arg4;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).l = arg5;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).m = arg6;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        api.w2.RelatedToLicenseExtensions$a$a$a.e(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** b(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        api.w2.RelatedToLicenseExtensions$a$a$a.f(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        api.w2.RelatedToLicenseExtensions$a$a$a.g(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** e(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Ly4/p;)V */
    public static void e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i6 = 0;
        o7 = arg8;
        o0 = "$telemetry";
        o8 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "$alreadyPurchasedDialogPage";
        o9 = arg2;
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "$enterActivationCodeDialogPage";
        o4 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "$onOpenBrowser";
        o10 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "$activity";
        o11 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "$activateLicenseUrl";
        o12 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "dialog";
        o13 = arg9;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        i0 = api.e.f.w3;
        o0 = ((api.android.view.View) o7).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o14 = api.w2.g.$allocate();
        o1 = o14;
        o2 = arg1;
        o3 = arg2;
        o5 = arg9;
        i6 = arg4;
        ((api.w2.g) o1).$init(o2, o3, o4, o5, i6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o14);
        i0 = api.e.f.v6;
        o0 = ((api.android.view.View) o7).findViewById(i0);
        o14 = o0;
        o14 = bridge.Runtime.cast(o14, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o15 = api.w2.h.$allocate();
        o0 = o15;
        o1 = arg1;
        o2 = arg2;
        o3 = arg9;
        o4 = arg5;
        o5 = arg6;
        o6 = arg7;
        ((api.w2.h) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o14).setOnClickListener(o15);
        return;
    }

    /** f(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        arg6 = "$telemetry";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg6);
        arg6 = "$alreadyPurchasedDialogPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
        arg6 = "$enterActivationCodeDialogPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg6);
        arg6 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg6);
        arg6 = api.z.EventName.EnterActivationCodeClick;
        ((api.M5.TelemetryViewModel) arg1).a(arg6, arg2);
        ((api.M5.TelemetryViewModel) arg1).b(arg3, arg2);
        ((api.y4.SceneDialog$p) arg4).e(arg5);
        return;
    }

    /** g(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        arg8 = "$telemetry";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg8);
        arg8 = "$alreadyPurchasedDialogPage";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg8);
        arg8 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg8);
        arg8 = "$onOpenBrowser";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg8);
        arg8 = "$activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg8);
        arg8 = "$activateLicenseUrl";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, arg8);
        arg8 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg7, arg8);
        arg8 = api.z.EventName.LoginClick;
        ((api.M5.TelemetryViewModel) arg1).a(arg8, arg2);
        ((api.y4.DialogInterface) arg3).dismiss();
        ((api.t7.Functions$a) arg4).invoke();
        o0 = api.g5.Navigation.a;
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg5;
        o2 = arg6;
        o3 = arg7;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** d(LE4/e;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).e;
        o3 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).i;
        o4 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).j;
        i5 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).k;
        o6 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).l;
        o7 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).m;
        o8 = ((api.w2.RelatedToLicenseExtensions$a$a$a) self).n;
        o0 = api.w2.f.$allocate();
        o1 = o0;
        ((api.w2.f) o1).$init(o2, o3, o4, i5, o6, o7, o8);
        ((api.E4.ActViewConfiguration$e) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.w2.RelatedToLicenseExtensions$a$a$a) self).d(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
