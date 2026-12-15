package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$h$b) */
public final class RelatedToImportExportSettingsExtensions$g$h$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;

    /** <init>(Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$h$b) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$g$h$b.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$samsungPayPermissionsState";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.O2.ImportUiState$j$k$j.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA2 = api.e.f.e1;
                    arg3 = ((api.android.view.View) arg2).findViewById(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i0 = ((api.O2.ImportUiState$j$k$j) arg1).b();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg3).setStartIconCustomEnabled(o0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    i0 = ((api.O2.ImportUiState$j$k$j) arg1).b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.e.e.K0;
                    block = 5; continue;
                case 4:
                    i0 = api.e.e.M0;
                case 5:
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.p5.StartImage$a.a(arg3, i0, i1, i2, o3);
                    iA2 = api.e.f.P0;
                    arg2 = ((api.android.view.View) arg2).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    iA2 = ((api.O2.ImportUiState$j$k$j) arg1).a();
                    arg3 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setStartIconCustomEnabled(arg3);
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    iA0 = ((api.O2.ImportUiState$j$k$j) arg1).a();
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = api.e.e.K0;
                    block = 8; continue;
                case 7:
                    iA0 = api.e.e.M0;
                case 8:
                    api.p5.StartImage$a.a(arg2, iA0, i1, i2, o3);
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$h$b) self).e;
        o1 = api.b2.Q.$allocate();
        ((api.b2.Q) o1).$init(o0);
        ((api.E4.ActViewConfiguration$e) arg1).a(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$h$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
