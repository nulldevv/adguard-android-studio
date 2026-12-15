package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x) */
public final class RelatedToImportExportSettingsExtensions$x {

    /** a(LF4/c;IILb2/p0;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$x.f(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(LO2/n;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.b2.RelatedToImportExportSettingsExtensions$x.g(arg1);
        return iA0;
    }

    /** c(Landroid/view/View;Ly4/p;Landroidx/recyclerview/widget/RecyclerView;LC5/c;Lt7/a;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$x.i(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** d(Landroid/view/View;Lb2/p0;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$x.j(arg1, arg2);
        return;
    }

    /** e(Landroid/app/Activity;Landroid/view/View;Lb2/p0;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$x.m(arg1, arg2, arg3);
        return;
    }

    /** f(LF4/c;IILb2/p0;Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$a$x$a.a;
                    i1 = ((api.java.lang.Enum) arg4).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = api.e.g.r;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    i0 = api.e.g.A;
                case 5:
                    o1 = api.b2.RelatedToImportExportSettingsExtensions$b$x$b.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$b$x$b) o1).$init(arg2, arg4, arg3, arg5);
                    ((api.F4.DefaultActPackager) arg1).e(i0, o1);
                    return;
            }
        }
    }

    /** g(LO2/n;)I */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$a$x$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA0 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA0 != i0) { block = 6; continue; }
                case 5:
                    iA0 = api.e.l.qm;
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    iA0 = api.e.l.nm;
                    block = 11; continue;
                case 8:
                    iA0 = api.e.l.pm;
                    block = 11; continue;
                case 9:
                    iA0 = api.e.l.om;
                    block = 11; continue;
                case 10:
                    iA0 = api.e.l.mm;
                case 11:
                    return iA0;
            }
        }
    }

    /** h(Lb2/w;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Landroid/view/View;III[ILt7/a;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA4 = null, oA5 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    o0 = "generateFileName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg9, o0);
                    i0 = 1;
                    if (arg7 == i0) { block = 4; continue; }
                case 1:
                    arg6 = 2;
                    if (arg7 == arg6) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    oA5 = api.b2.RelatedToImportExportSettingsExtensions$c$x$c.$allocate();
                    o0 = oA5;
                    o1 = arg1;
                    o2 = arg3;
                    i3 = arg5;
                    o4 = arg2;
                    o5 = arg4;
                    ((api.b2.RelatedToImportExportSettingsExtensions$c$x$c) o0).$init(o1, o2, i3, o4, o5);
                    arg1 = "android.permission.READ_EXTERNAL_STORAGE";
                    api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.b(arg2, arg1, arg8, oA5);
                    block = 5; continue;
                case 4:
                    oA4 = api.b2.RelatedToImportExportSettingsExtensions$d.$allocate();
                    o0 = oA4;
                    o1 = arg1;
                    o2 = arg3;
                    i3 = arg6;
                    o4 = arg9;
                    o5 = arg2;
                    o6 = arg4;
                    ((api.b2.RelatedToImportExportSettingsExtensions$d) o0).$init(o1, o2, i3, o4, o5, o6);
                    arg1 = "android.permission.WRITE_EXTERNAL_STORAGE";
                    api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.b(arg2, arg1, arg8, oA4);
                case 5:
                    return;
            }
        }
    }

    /** i(Landroid/view/View;Ly4/p;Landroidx/recyclerview/widget/RecyclerView;LC5/c;Lt7/a;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.b2.RelatedToImportExportSettingsExtensions$e.$allocate();
        ((api.b2.RelatedToImportExportSettingsExtensions$e) o0).$init(arg2, arg4, arg3, arg5);
        api.W4.ListenerExtensions.b(arg1, o0);
        return;
    }

    /** j(Landroid/view/View;Lb2/p0;)V */
    public static void j(Object view, Object showSnackStrategy) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(view);
                    view = api.b2.RelatedToImportExportSettingsExtensions$a$x$a.a;
                    iA1 = ((api.java.lang.Enum) showSnackStrategy).ordinal();
                    iA0 = ((int[]) view)[iA1];
                    iA1 = 1;
                    i1 = 2;
                    if (iA0 == iA1) { block = 4; continue; }
                case 1:
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    iA0 = api.e.l.bk;
                    block = 5; continue;
                case 3:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 4:
                    iA0 = api.e.l.Il;
                case 5:
                    view = ((api.a5.AbstractSnackBuilder) o0).r(iA0);
                    view = bridge.Runtime.cast(view, api.a5.SnackMessageBuilder.class);
                    iA1 = api.e.e.c1;
                    i0 = 0;
                    o0 = null;
                    i2 = 0;
                    o2 = null;
                    view = api.a5.SnackMessageBuilder$a.b(view, iA1, i0, i1, o2);
                    view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) view).y();
                    return;
            }
        }
    }

    /** k(Lb2/w;Landroidx/activity/ComponentActivity;LN2/a;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void k(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "exportViewModel";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg1);
        arg1 = "navigateTo";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
        arg1 = api.b2.RelatedToImportExportSettingsExtensions$f.$allocate();
        o0 = arg1;
        o1 = arg3;
        o2 = arg4;
        o3 = arg6;
        o4 = arg2;
        o5 = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$f) o0).$init(o1, o2, o3, o4, o5);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Export settings";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg2;
        o4 = arg1;
        api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** l(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V */
    public static void l(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "importViewModel";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "navigateTo";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
        arg1 = api.b2.RelatedToImportExportSettingsExtensions$g.$allocate();
        o0 = arg1;
        o1 = arg3;
        o2 = arg6;
        o3 = arg2;
        o4 = arg4;
        o5 = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$g) o0).$init(o1, o2, o3, o4, o5);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Import settings";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg2;
        o4 = arg1;
        api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** m(Landroid/app/Activity;Landroid/view/View;Lb2/p0;)V */
    public static void m(Object activity, Object view, Object warningStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Access denied for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(warningStrategy);
        o3 = ((api.java.lang.StringBuilder) o0).$toString();
        o6 = api.b2.RelatedToImportExportSettingsExtensions$h.$allocate();
        ((api.b2.RelatedToImportExportSettingsExtensions$h) o6).$init(warningStrategy, activity, view);
        i7 = 4;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = activity;
        api.C4.DefaultDialogPackager$c.b(o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** n(Lb2/w;Landroidx/fragment/app/Fragment;ILt7/a;)V */
    public static void n(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "generateFileName";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg1);
        o0 = api.g5.FileManagerWrapper.a;
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg2;
        i2 = arg3;
        o3 = arg4;
        api.g5.FileManagerWrapper.k(o0, o1, i2, o3, o4, i5, o6);
        return;
    }

    /** o(Lb2/w;Landroidx/fragment/app/Fragment;I)V */
    public static void o(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        o0 = api.g5.FileManagerWrapper.a;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg2;
        i2 = arg3;
        api.g5.FileManagerWrapper.i(o0, o1, i2, o3, i4, o5);
        return;
    }
}
