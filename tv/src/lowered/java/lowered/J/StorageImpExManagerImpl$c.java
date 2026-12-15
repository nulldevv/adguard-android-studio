package lowered.J;

/** StorageImpExManagerImpl.kt (J.p$c) */
public final class StorageImpExManagerImpl$c {
    /** Landroid/net/Uri; */
    public Object e;
    /** LJ/p; */
    public Object i;

    /** <init>(Landroid/net/Uri;LJ/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.J.StorageImpExManagerImpl$c) self).e = arg1;
        ((api.J.StorageImpExManagerImpl$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lf0/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = api.f0.CollectRequisiteExportResult$b.$allocate();
                    o0 = "Exception is caught";
                    ((api.f0.CollectRequisiteExportResult$b) o2).$init(o0);
                    o3 = api.J.StorageImpExManagerImpl.p();
                    o0 = ((api.J.StorageImpExManagerImpl$c) o1).e;
                    o4 = ((api.J.StorageImpExManagerImpl$c) o1).i;
                case 1:
                    try {
                        o5 = api.J.StorageImpExManagerImpl.p();
                        o6 = "Request \'collect the data to export\' received";
                        ((api.F2.Logger) o5).info(o6);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.f0.CollectRequisiteExportResult$d.b;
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
                        o5 = api.J.StorageImpExManagerImpl.j(o4);
                        o0 = ((api.J.ImpExFileExtensionResolver) o5).a(o0);
                        o5 = ((api.J.ImpExFileExtensionResolver$a) o0).b();
                        if (o5 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o6 = api.M.ImpExFileExtension.Zip;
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
                        o0 = api.J.StorageImpExManagerImpl.r(o4);
                        o0 = ((api.J.ImpExMigrationStorageFactory) o0).a();
                        o5 = api.J.StorageImpExManagerImpl.g(o4);
                        o6 = api.J.StorageImpExManagerImpl.x(o4);
                        o7 = api.J.StorageImpExManagerImpl.t(o4);
                        o8 = api.J.StorageImpExManagerImpl.c(o4);
                        o9 = api.J.StorageImpExManagerImpl.e(o4);
                        o10 = api.J.StorageImpExManagerImpl.m(o4);
                        o11 = api.J.StorageImpExManagerImpl.n(o4);
                        o12 = api.J.StorageImpExManagerImpl.o(o4);
                        o13 = api.J.StorageImpExManagerImpl.q(o4);
                        o14 = api.J.StorageImpExManagerImpl.s(o4);
                        o15 = api.J.StorageImpExManagerImpl.v(o4);
                        o16 = api.J.StorageImpExManagerImpl.w(o4);
                        o17 = api.J.StorageImpExManagerImpl.i(o4);
                        o18 = api.J.StorageImpExManagerImpl.l(o4);
                        o19 = api.J.StorageImpExManagerImpl.f(o4);
                        o20 = api.J.StorageImpExManagerImpl.y(o4);
                        o21 = api.J.StorageImpExManagerImpl.z(o4);
                        o22 = api.J.StorageImpExManagerImpl.u(o4);
                        o23 = api.J.StorageImpExManagerImpl.k(o4);
                        o5 = ((api.K.ExportAssistant) o5).a(o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23);
                        o4 = api.J.StorageImpExManagerImpl.d(o4);
                        o4 = ((api.K.a) o4).b(o5);
                        o6 = api.J.Comparisons$c$a.$allocate();
                        ((api.J.Comparisons$c$a) o6).$init();
                        o4 = api.n6.q.S0(o4, o6);
                        o6 = api.f0.CollectRequisiteExportResult$a.$allocate();
                        o7 = api.f0.RequisiteForExport.$allocate();
                        o4 = api.n6.q.b1(o4);
                        ((api.f0.RequisiteForExport) o7).$init(o0, o5, o4);
                        ((api.f0.CollectRequisiteExportResult$a) o6).$init(o7);
                        o2 = o6;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = api.f0.CollectRequisiteExportResult$c.$allocate();
                        o0 = ((api.J.ImpExFileExtensionResolver$a) o0).a();
                        ((api.f0.CollectRequisiteExportResult$c) o4).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    o2 = o4;
                    block = 14; continue;
                case 13:
                    o4 = "Unknown error occurred while collecting the data to import";
                    ((api.F2.Logger) o3).error(o4, o0);
                case 14:
                    return o2;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.StorageImpExManagerImpl$c) self).a();
        return o0;
    }
}
