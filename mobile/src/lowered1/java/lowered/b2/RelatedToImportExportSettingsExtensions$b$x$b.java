package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$b) */
public final class RelatedToImportExportSettingsExtensions$b$x$b {
    public int e;
    /** Lb2/p0; */
    public Object i;
    public int j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;

    /** <init>(ILb2/p0;ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).k = arg4;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(ILb2/p0;ILkotlin/jvm/functions/Function1;Landroid/view/View;Ly4/p;)V */
    public static void a(int arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$b$x$b.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(ILb2/p0;ILkotlin/jvm/functions/Function1;Landroid/view/View;Ly4/p;)V */
    public static void c(int arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$navigateTo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) arg5).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = api.e.f.D6;
                    oA0 = ((api.android.view.View) arg5).findViewById(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.android.widget.TextView.class);
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$b$b.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 63;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = "showSupportFragment";
                    o4 = "getContext(...)";
                    if (iA1 == i2) { block = 7; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 == i2) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    arg2 = ((api.android.view.View) arg5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o4);
                    i5 = api.e.b.G;
                    iA1 = api.y3.ColorExtensions.a(arg2, i5);
                    i5 = 0;
                    o5 = null;
                    arg2 = api.y3.ColorExtensions.c(iA1, i5);
                    arg5 = ((api.android.view.View) arg5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o4);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    if (arg3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.java.util.Arrays.copyOf(arg2, i2);
                    arg2 = ((api.android.content.Context) arg5).getString(arg3, arg2);
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 6:
                    ((api.android.widget.TextView) oA0).setText(o1);
                    block = 11; continue;
                case 7:
                    arg2 = ((api.android.view.View) arg5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o4);
                    arg5 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    if (arg3 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg5 = api.java.util.Arrays.copyOf(arg5, i2);
                    arg2 = ((api.android.content.Context) arg2).getString(arg3, arg5);
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 10:
                    ((api.android.widget.TextView) oA0).setText(o1);
                case 11:
                    arg2 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(oA0);
                    oA2 = api.b2.RelatedToImportExportSettingsExtensions$b$a.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$b$a) oA2).$init(arg4, arg6);
                    oA2 = api.e7.Tuples$t.a(o3, oA2);
                    oA2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) oA2};
                    ((api.j5.CustomizableLinkMovementMethod) arg2).$init(oA0, oA2);
                    ((api.android.widget.TextView) oA0).setMovementMethod(arg2);
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).e;
        o1 = ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).i;
        i2 = ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).j;
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).k;
        o4 = api.b2.y.$allocate();
        ((api.b2.y) o4).$init(i0, o1, i2, o3);
        ((api.E4.ActViewConfiguration$e) arg1).a(o4);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
