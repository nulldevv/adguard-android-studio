package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$n$a$a) */
public final class RelatedToImportExportSettingsExtensions$g$n$a$a {
    /** Lkotlin/jvm/internal/D; */
    public Object e;
    /** LN2/b; */
    public Object i;
    /** Landroidx/activity/ComponentActivity; */
    public Object j;
    /** LC5/c; */
    public Object k;
    public int l;

    /** <init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;ILy4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;ILy4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA5 = 0;
        o0 = "$leavingForSettings";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$importViewModel";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "$dialogHolder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        arg6 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg7, arg6);
        iA5 = 1;
        ((api.kotlin.jvm.internal.Ref$D) arg1).e = iA5;
        arg6 = api.O2.ImportUiState$n$i$n.a;
        ((api.N2.b) arg2).k0(arg6);
        o0 = api.g5.Navigation.a;
        o2 = api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a$a.$allocate();
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a$a) o2).$init(arg1, arg4, arg5);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg3;
        api.g5.Navigation.i(o0, o1, o2, o3, i4, o5);
        return;
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i7 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.Ds;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).e;
        o4 = ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).i;
        o5 = ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).j;
        o6 = ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).k;
        i7 = ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).l;
        o0 = api.b2.a0.$allocate();
        o2 = o0;
        ((api.b2.a0) o2).$init(o3, o4, o5, o6, i7);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$n$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
