package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$q) */
public final class RelatedToImportExportSettingsExtensions$g$q {
    /** LO2/l; */
    public Object e;
    /** LN2/b; */
    public Object i;
    /** Landroid/net/Uri; */
    public Object j;

    /** <init>(LO2/l;LN2/b;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.Nl;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        i0 = api.e.g.j5;
        o1 = api.b2.RelatedToImportExportSettingsExtensions$g$q$a.$allocate();
        o2 = ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).e;
        o3 = ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).i;
        o4 = ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).j;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$q$a) o1).$init(o2, o3, o4);
        ((api.F4.DefaultActPackager) arg1).e(i0, o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$q) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
