package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$l$a$a) */
public final class RelatedToImportExportSettingsExtensions$g$l$a$a {
    /** Lkotlin/jvm/internal/D; */
    public Object e;
    /** LN2/b; */
    public Object i;
    /** Landroidx/activity/ComponentActivity; */
    public Object j;
    /** Lkotlin/jvm/internal/D; */
    public Object k;
    /** LC5/c; */
    public Object l;
    public int m;

    /** <init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).l = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg4;
                    o3 = arg5;
                    i4 = arg6;
                    o5 = "$leavingForSettings";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o5);
                    o5 = "$importViewModel";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o5);
                    o5 = "$activity";
                    o7 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o5);
                    o5 = "$usageAccessUnavailableForSamsungPay";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o5);
                    o5 = "$dialogHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o5);
                    o5 = "dialog";
                    o6 = arg7;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o5);
                    o5 = "<anonymous parameter 1>";
                    o6 = arg8;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o5);
                    i5 = 1;
                    ((api.kotlin.jvm.internal.Ref$D) o0).e = i5;
                    o5 = api.O2.ImportUiState$l$i$l.a;
                    ((api.N2.b) arg2).k0(o5);
                    o1 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o6 = api.g5.Navigation.a;
                    o8 = api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a$a.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a$a) o8).$init(arg1, arg4, o3, i4);
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o7 = arg3;
                    api.g5.Navigation.t(o6, o7, o8, o9, i10, o11);
                    block = 3; continue;
                case 2:
                    o6 = api.g5.Navigation.a;
                    o8 = api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a$b.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a$b) o8).$init(arg1, arg4, o3, i4);
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o7 = arg3;
                    api.g5.Navigation.n(o6, o7, o8, o9, i10, o11);
                case 3:
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i8 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.mv;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).e;
        o4 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).i;
        o5 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).j;
        o6 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).k;
        o7 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).l;
        i8 = ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).m;
        o0 = api.b2.X.$allocate();
        o2 = o0;
        ((api.b2.X) o2).$init(o3, o4, o5, o6, o7, i8);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$l$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
