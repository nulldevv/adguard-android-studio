package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$a$b$b) */
public final class RelatedToLicenseExtensions$a$b$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** LM5/a; */
    public Object i;
    /** Lz/e; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Landroid/app/Activity; */
    public Object l;
    public String m;
    /** Lz/e; */
    public Object n;

    /** <init>(Lkotlin/jvm/internal/G;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).e = arg1;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).i = arg2;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).j = arg3;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).k = arg4;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).l = arg5;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).m = arg6;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        api.w2.RelatedToLicenseExtensions$a$b$b.d(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** b(LM5/a;Lz/e;Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        api.w2.RelatedToLicenseExtensions$a$b$b.e(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** d(Lkotlin/jvm/internal/G;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;Landroid/view/View;Ly4/p;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = arg1;
                    o0 = arg8;
                    o1 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = "$telemetry";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o1);
                    o1 = "$enterActivationCodeDialogPage";
                    o4 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o1);
                    o1 = "$onActivateLicense";
                    o5 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o1);
                    o1 = "$activity";
                    o6 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o1);
                    o1 = "$adBlockerUrl";
                    o8 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
                    o1 = "$refPage";
                    o9 = arg7;
                    api.kotlin.jvm.internal.Intrinsics.g(o9, o1);
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = "dialog";
                    o7 = arg9;
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o1);
                    i1 = api.e.f.C1;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.ConstructButton.class);
                    i1 = api.e.f.j2;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    ((api.kotlin.jvm.internal.Ref$G) o3).e = o0;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.w2.InputExtensions$a$b$b$b.$allocate();
                    ((api.w2.InputExtensions$a$b$b$b) o1).$init(arg1, o10);
                    ((api.p5.Edit) o0).k(o1);
                case 2:
                    o11 = api.w2.k.$allocate();
                    o0 = o11;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg1;
                    o4 = o10;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg9;
                    o8 = arg6;
                    o9 = arg7;
                    ((api.w2.k) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o10).setOnClickListener(o11);
                    return;
            }
        }
    }

    /** e(LM5/a;Lz/e;Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o2 = "$telemetry";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    o2 = "$enterActivationCodeDialogPage";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o2);
                    o2 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o2);
                    o2 = "$onActivateLicense";
                    o3 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    o2 = "$activity";
                    o6 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o2);
                    o2 = "$dialog";
                    o7 = arg7;
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o2);
                    o2 = "$adBlockerUrl";
                    o8 = arg8;
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o2);
                    o2 = "$refPage";
                    o9 = arg9;
                    api.kotlin.jvm.internal.Intrinsics.g(o9, o2);
                    o2 = api.z.EventName.ActivateButtonClick;
                    ((api.M5.TelemetryViewModel) arg1).a(o2, arg2);
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o4).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i1 = 1;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 13; continue; }
                case 2:
                    i2 = api.N8.o.y(o0);
                    i2 = i2 ^ i1;
                    i10 = 0;
                    o10 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = o0;
                    block = 5; continue;
                case 4:
                    o2 = o10;
                case 5:
                    if (o2 == null) { block = 13; continue; }
                case 6:
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o4).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i11 = 0;
                    o11 = null;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(i11);
                case 9:
                    if (o5 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructButton) o5).setEnabled(i11);
                case 12:
                    i0 = api.e.e.w3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructButton) o5).j(i0, i1);
                    o0 = api.v3.d.a;
                    o1 = api.m3.Threading.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.v3.d) o0).f(o1, o10);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.m3.Threading.class);
                    o11 = ((api.m3.Threading) o10).getBackground();
                    o12 = api.w2.RelatedToLicenseExtensions$a$b$b$a.$allocate();
                    o0 = o12;
                    o1 = arg5;
                    o3 = o10;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    ((api.w2.RelatedToLicenseExtensions$a$b$b$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    ((api.m3.WorkExecutor$P) o11).d(o12);
                    return;
                case 13:
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o4).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    i2 = api.e.l.Lf;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i2, i1);
                case 15:
                    return;
            }
        }
    }

    /** c(LE4/e;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).e;
        o3 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).i;
        o4 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).j;
        o5 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).k;
        o6 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).l;
        o7 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).m;
        o8 = ((api.w2.RelatedToLicenseExtensions$a$b$b) self).n;
        o0 = api.w2.j.$allocate();
        o1 = o0;
        ((api.w2.j) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        ((api.E4.ActViewConfiguration$e) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.w2.RelatedToLicenseExtensions$a$b$b) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
