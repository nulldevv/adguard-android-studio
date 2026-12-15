package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$f$d$a$b$b) */
public final class RelatedToImportExportSettingsExtensions$f$d$a$b$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** LN2/a; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;LN2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i4 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.O2.ExportUiState$a$f$a.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.O2.ExportUiState$a$f$a) o0).d();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).e;
                    o2 = ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.O2.CategoryItem.class);
                    o4 = api.b2.RelatedToImportExportSettingsExtensions$o.$allocate();
                    o7 = api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$a.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$a) o7).$init(o1, o6);
                    o8 = api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$b.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$b) o8).$init(o1);
                    o9 = api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$c.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$c) o9).$init(o1);
                    i10 = api.e.l.dk;
                    o11 = api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$d.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$f$d$a$b$b$d) o11).$init(o2, o6);
                    o5 = o4;
                    ((api.b2.RelatedToImportExportSettingsExtensions$o) o5).$init(o6, o7, o8, o9, i10, o11);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 5:
                    o3 = api.f7.q.m();
                case 6:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
