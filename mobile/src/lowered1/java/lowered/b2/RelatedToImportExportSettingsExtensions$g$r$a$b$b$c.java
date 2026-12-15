package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$r$a$b$b$c) */
public final class RelatedToImportExportSettingsExtensions$g$r$a$b$b$c {
    /** Lkotlin/jvm/internal/G; */
    public Object e;

    /** <init>(Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$c) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.O2.ImportUiState$e$k$e.class);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.O2.ImportUiState$e$k$e) o0).d();
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.O2.CategoryItem.class);
                    o2 = ((api.O2.CategoryItem) o2).getCategory();
                    o3 = api.L.Category.Filters;
                    if (o2 != o3) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.O2.CategoryItem.class);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.O2.CategoryItem) o1).getChecked();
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
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$r$a$b$b$c) self).invoke();
        return o0;
    }
}
