package lowered.L;

/** StorageImpExManagerImpl.kt (L.r$d) */
public final class StorageImpExManagerImpl$d {
    /** Landroid/net/Uri; */
    public Object e;
    /** LL/r; */
    public Object i;

    /** <init>(Landroid/net/Uri;LL/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L.StorageImpExManagerImpl$d) self).e = arg1;
        ((api.L.StorageImpExManagerImpl$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lj0/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = api.j0.CollectRequisiteExportResult$b.$allocate();
                    o0 = "Exception is caught";
                    ((api.j0.CollectRequisiteExportResult$b) o2).$init(o0);
                    o3 = api.L.StorageImpExManagerImpl.x();
                    o0 = ((api.L.StorageImpExManagerImpl$d) o1).e;
                    o4 = ((api.L.StorageImpExManagerImpl$d) o1).i;
                case 1:
                    try {
                        o5 = api.L.StorageImpExManagerImpl.x();
                        o6 = "Request \'collect the data to export\' received";
                        ((api.C3.Logger) o5).info(o6);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.j0.CollectRequisiteExportResult$d.b;
                        o2 = o0;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o5 = api.L.StorageImpExManagerImpl.o(o4);
                        o0 = ((api.L.ImpExFileExtensionResolver) o5).a(o0);
                        o5 = ((api.L.ImpExFileExtensionResolver$a) o0).b();
                        if (o5 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o6 = api.Q.ImpExFileExtension.Zip;
                        if (o5 != o6) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        i5 = 0;
                        o5 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (o5 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o0 = api.L.StorageImpExManagerImpl.A(o4);
                        o0 = ((api.L.ImpExMigrationStorageFactory) o0).a();
                        o5 = api.L.StorageImpExManagerImpl.l(o4);
                        o6 = api.L.StorageImpExManagerImpl.G(o4);
                        o7 = api.L.StorageImpExManagerImpl.C(o4);
                        o8 = api.L.StorageImpExManagerImpl.h(o4);
                        o9 = api.L.StorageImpExManagerImpl.j(o4);
                        o10 = api.L.StorageImpExManagerImpl.s(o4);
                        o11 = api.L.StorageImpExManagerImpl.t(o4);
                        o12 = api.L.StorageImpExManagerImpl.w(o4);
                        o13 = api.L.StorageImpExManagerImpl.y(o4);
                        o14 = api.L.StorageImpExManagerImpl.B(o4);
                        o15 = api.L.StorageImpExManagerImpl.E(o4);
                        o16 = api.L.StorageImpExManagerImpl.F(o4);
                        o17 = api.L.StorageImpExManagerImpl.n(o4);
                        o18 = api.L.StorageImpExManagerImpl.r(o4);
                        o19 = api.L.StorageImpExManagerImpl.k(o4);
                        o20 = api.L.StorageImpExManagerImpl.J(o4);
                        o21 = api.L.StorageImpExManagerImpl.K(o4);
                        o22 = api.L.StorageImpExManagerImpl.D(o4);
                        o23 = api.L.StorageImpExManagerImpl.q(o4);
                        o5 = ((api.M.ExportAssistant) o5).b(o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23);
                        o4 = api.L.StorageImpExManagerImpl.i(o4);
                        o4 = ((api.M.a) o4).b(o5);
                        o6 = api.L.Comparisons$d$a.$allocate();
                        ((api.L.Comparisons$d$a) o6).$init();
                        o4 = api.f7.q.S0(o4, o6);
                        o6 = api.j0.CollectRequisiteExportResult$a.$allocate();
                        o7 = api.j0.RequisiteForExport.$allocate();
                        o4 = api.f7.q.b1(o4);
                        ((api.j0.RequisiteForExport) o7).$init(o0, o5, o4);
                        ((api.j0.CollectRequisiteExportResult$a) o6).$init(o7);
                        o2 = o6;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = api.j0.CollectRequisiteExportResult$c.$allocate();
                        o0 = ((api.L.ImpExFileExtensionResolver$a) o0).a();
                        ((api.j0.CollectRequisiteExportResult$c) o4).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    o2 = o4;
                    block = 14; continue;
                case 13:
                    o4 = "Unknown error occurred while collecting the data to import";
                    ((api.C3.Logger) o3).error(o4, o0);
                case 14:
                    return o2;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L.StorageImpExManagerImpl$d) self).a();
        return o0;
    }
}
