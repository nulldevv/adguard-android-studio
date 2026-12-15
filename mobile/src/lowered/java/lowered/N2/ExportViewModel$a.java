package lowered.N2;

/** ExportViewModel.kt (N2.a$a) */
public final class ExportViewModel$a {
    /** LN2/a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.N2.ExportViewModel$a.$allocate();
        ((api.N2.ExportViewModel$a) o0).$init();
        api.N2.ExportViewModel$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LO2/e;)LO2/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.O2.ExportUiState$e) arg1).d();
                    i0 = (o0 instanceof api.O2.ExportUiState$a$f$a ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.O2.ExportUiState$e) arg1).d();
                    o0 = bridge.Runtime.cast(o0, api.O2.ExportUiState$a$f$a.class);
                    i0 = ((api.O2.ExportUiState$a$f$a) o0).c();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.O2.ExportUiState$e) arg1).d();
                    o0 = bridge.Runtime.cast(o0, api.O2.ExportUiState$a$f$a.class);
                    o0 = ((api.O2.ExportUiState$a$f$a) o0).d();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.O2.CategoryItem.class);
                    i1 = ((api.O2.CategoryItem) o1).getChecked();
                    if (i1 == 0) { block = 8; continue; }
                case 10:
                    o0 = ((api.O2.ExportUiState$e) arg1).d();
                    o0 = bridge.Runtime.cast(o0, api.O2.ExportUiState$a$f$a.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o0 = api.O2.ExportUiState$a$f$a.b(o0, o1, i2, i2, o1);
                    arg1 = api.O2.ExportUiState$e.b(arg1, o1, o0, i2, o1);
                case 11:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.O2.ExportUiState$e.class);
        arg1 = ((api.N2.ExportViewModel$a) self).a(arg1);
        return arg1;
    }
}
