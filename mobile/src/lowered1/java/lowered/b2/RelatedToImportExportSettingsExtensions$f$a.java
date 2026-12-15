package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$f$a) */
public final class RelatedToImportExportSettingsExtensions$f$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** LC5/c; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    /** Lkotlin/jvm/internal/G; */
    public Object p;
    /** LC5/c; */
    public Object q;

    /** <init>(Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIIILkotlin/jvm/internal/G;LC5/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9, Object arg10) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).l = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).m = arg6;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).n = arg7;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).o = arg8;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).p = arg9;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LO2/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.O2.ExportUiState$e) arg1).d();
                    i0 = (arg1 instanceof api.O2.ExportUiState$a$f$a ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).e;
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = arg1;
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).i;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.RelatedToImportExportSettingsExtensions$r.class);
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.ExportUiState$a$f$a.class);
                    i1 = ((api.O2.ExportUiState$a$f$a) arg1).c();
                    arg1 = ((api.O2.ExportUiState$a$f$a) arg1).d();
                    i2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.O2.CategoryItem.class);
                    i2 = ((api.O2.CategoryItem) o2).getChecked();
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    i3 = 1;
                case 9:
                    ((api.b2.RelatedToImportExportSettingsExtensions$r) o0).a(i1, i3);
                case 10:
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).j;
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerAssistant.class);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.N4.RecyclerAssistant) arg1).a();
                case 12:
                    iA1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).k;
                    block = 21; continue;
                case 13:
                    i0 = (arg1 instanceof api.O2.ExportUiState$b$f$b ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    iA1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).l;
                    block = 21; continue;
                case 15:
                    i0 = (arg1 instanceof api.O2.ExportUiState$h ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).m;
                    block = 21; continue;
                case 17:
                    i0 = (arg1 instanceof api.O2.ExportUiState$g ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    iA1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).n;
                    block = 21; continue;
                case 19:
                    o0 = api.O2.ExportUiState$c$f$c.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 27; continue; }
                case 20:
                    iA1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).o;
                case 21:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).p;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 != null) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 == iA1) { block = 26; continue; }
                case 24:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).p;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o1;
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).q;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.y4.SceneDialog$p.class);
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.y4.SceneDialog$p) o0).e(iA1);
                case 26:
                    return;
                case 27:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.O2.ExportUiState$e.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$f$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
