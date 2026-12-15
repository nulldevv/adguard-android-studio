package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$i) */
public final class RelatedToImportExportSettingsExtensions$g$i {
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
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).l = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i8 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.g.T;
        ((api.F4.DefaultActPackager) arg1).k(i0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.im;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.F4.DefaultActPackager) arg1).h();
        i1 = api.e.l.hm;
        ((api.C4.MessageViewPackager$f) o0).g(i1);
        o0 = api.b2.RelatedToImportExportSettingsExtensions$g$i$a.$allocate();
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).e;
        o4 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).i;
        o5 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).j;
        o6 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).k;
        o7 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).l;
        i8 = ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).m;
        o2 = o0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i$a) o2).$init(o3, o4, o5, o6, o7, i8);
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$i) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
