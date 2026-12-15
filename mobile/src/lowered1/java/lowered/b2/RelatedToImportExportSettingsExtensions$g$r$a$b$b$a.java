package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$r$a$b$b$a) */
public final class RelatedToImportExportSettingsExtensions$g$r$a$b$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** LO2/a; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;LO2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.O2.ImportUiState$e$k$e.class);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.O2.ImportUiState$e$k$e) o0).d();
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$a) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.O2.CategoryItem.class);
                    o3 = ((api.O2.CategoryItem) o3).getCategory();
                    o4 = ((api.O2.CategoryItem) o1).getCategory();
                    if (o3 != o4) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.O2.CategoryItem.class);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.O2.CategoryItem) o2).getChecked();
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$a) self).invoke();
        return o0;
    }
}
