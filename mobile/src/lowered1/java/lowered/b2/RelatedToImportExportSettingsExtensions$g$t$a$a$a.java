package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$g$t$a$a$a) */
public final class RelatedToImportExportSettingsExtensions$g$t$a$a$a {
    /** Ljava/util/Set; */
    public Object e;

    /** <init>(Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$g$t$a$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$g$t$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$g$t$a$a$a) self).e;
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
                    o2 = bridge.Runtime.cast(o2, api.O2.ImportUiState$n.class);
                    o3 = api.b2.RelatedToImportExportSettingsExtensions$q0.$allocate();
                    ((api.b2.RelatedToImportExportSettingsExtensions$q0) o3).$init(o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o1);
                    return;
            }
        }
    }
}
