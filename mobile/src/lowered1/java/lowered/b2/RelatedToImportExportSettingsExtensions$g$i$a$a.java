package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$i$a$a) */
public final class RelatedToImportExportSettingsExtensions$g$i$a$a {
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
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).l = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA6 = 0;
        o0 = "$leavingForSettings";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$importViewModel";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "$usageAccessUnavailableForSamsungPay";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "$dialogHolder";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
        arg7 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg8, arg7);
        iA6 = 1;
        ((api.kotlin.jvm.internal.Ref$D) arg1).e = iA6;
        arg7 = api.O2.ImportUiState$m$i$m.a;
        ((api.N2.b) arg2).k0(arg7);
        o0 = api.g5.Navigation.a;
        o2 = api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a$a.$allocate();
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a$a) o2).$init(arg1, arg4, arg5, arg6);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg3;
        api.g5.Navigation.t(o0, o1, o2, o3, i4, o5);
        return;
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i8 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.gm;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).e;
        o4 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).i;
        o5 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).j;
        o6 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).k;
        o7 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).l;
        i8 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).m;
        o0 = api.b2.U.$allocate();
        o2 = o0;
        ((api.b2.U) o2).$init(o3, o4, o5, o6, o7, i8);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
