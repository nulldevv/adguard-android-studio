package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$b$a) */
public final class RelatedToImportExportSettingsExtensions$b$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Ly4/p; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function1;Ly4/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.RelatedToImportExportSettingsExtensions$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$b$a) self).e;
        i1 = api.e.f.w5;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$b$a) self).i;
        ((api.y4.DialogInterface) o0).dismiss();
        return;
    }
}
