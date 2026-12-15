package lowered.N2;

/** ImportViewModel.kt (N2.b$d) */
public final class ImportViewModel$d {
    /** LN2/b; */
    public Object e;
    /** Lj0/e; */
    public Object i;
    /** LO2/c; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(LN2/b;Lj0/e;LO2/c;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.N2.ImportViewModel$d) self).e = arg1;
        ((api.N2.ImportViewModel$d) self).i = arg2;
        ((api.N2.ImportViewModel$d) self).j = arg3;
        ((api.N2.ImportViewModel$d) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.N2.ImportViewModel$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.N2.ImportViewModel$d) self).e;
                        o0 = api.N2.b.p(o0);
                        o1 = ((api.N2.ImportViewModel$d) self).i;
                        ((api.L.StorageImpExManager) o0).b(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.N2.ImportViewModel$d) self).e;
                    o0 = api.N2.b.o(o0);
                    o1 = api.N2.ImportViewModel$d$b.$allocate();
                    o2 = ((api.N2.ImportViewModel$d) self).j;
                    o3 = ((api.N2.ImportViewModel$d) self).k;
                    o4 = ((api.N2.ImportViewModel$d) self).e;
                    ((api.N2.ImportViewModel$d$b) o1).$init(o2, o3, o4);
                    ((api.f5.DataModelUiAdapter) o0).d(o1);
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = api.l3.KitUncaughtErrorHandler$f.a();
                    o2 = "import-execute";
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, o2);
                    o1 = api.N2.b.m();
                    o2 = "Import failed";
                    ((api.C3.Logger) o1).error(o2, o0);
                    o0 = ((api.N2.ImportViewModel$d) self).e;
                    o0 = api.N2.b.o(o0);
                    o1 = api.N2.ImportViewModel$d$a.e;
                    ((api.f5.DataModelUiAdapter) o0).d(o1);
                    return;
            }
        }
    }
}
