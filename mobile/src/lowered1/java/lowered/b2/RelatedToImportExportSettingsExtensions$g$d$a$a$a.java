package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$d$a$a$a) */
public final class RelatedToImportExportSettingsExtensions$g$d$a$a$a {
    /** LO2/k$b; */
    public Object e;

    /** <init>(LO2/k$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$d$a$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$d$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$l.$allocate();
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$g$d$a$a$a) self).e;
                    o1 = ((api.O2.ImportUiState$b$k$b) o1).a();
                    i1 = ((api.java.util.List) o1).size();
                    ((api.b2.RelatedToImportExportSettingsExtensions$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$d$a$a$a) self).e;
                    o0 = ((api.O2.ImportUiState$b$k$b) o0).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    o3 = api.b2.RelatedToImportExportSettingsExtensions$n.$allocate();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o4 = ((api.p1.Filter) o4).getName();
                    o5 = ((api.p1.FilterWithMeta) o2).a();
                    o5 = ((api.p1.Filter) o5).getDescription();
                    o2 = ((api.p1.FilterWithMeta) o2).a();
                    o2 = ((api.p1.Filter) o2).getHomepage();
                    ((api.b2.RelatedToImportExportSettingsExtensions$n) o3).$init(o4, o5, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o1);
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$k.$allocate();
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$g$d$a$a$a) self).e;
                    o1 = ((api.O2.ImportUiState$b$k$b) o1).b();
                    ((api.b2.RelatedToImportExportSettingsExtensions$k) o0).$init(o1);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }
}
