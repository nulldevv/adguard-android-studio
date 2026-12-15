package lowered.L;

/** StorageImpExManagerImpl.kt (L.r$e) */
public final class StorageImpExManagerImpl$e {
    /** Landroid/net/Uri; */
    public Object e;
    /** LL/r; */
    public Object i;

    /** <init>(Landroid/net/Uri;LL/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L.StorageImpExManagerImpl$e) self).e = arg1;
        ((api.L.StorageImpExManagerImpl$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lj0/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j0.CollectRequisiteImportResult$c.$allocate();
                    o1 = "Exception is caught";
                    ((api.j0.CollectRequisiteImportResult$c) o0).$init(o1);
                    o1 = api.L.StorageImpExManagerImpl.x();
                    o2 = ((api.L.StorageImpExManagerImpl$e) self).e;
                    o3 = ((api.L.StorageImpExManagerImpl$e) self).i;
                case 1:
                    try {
                        o4 = api.L.StorageImpExManagerImpl.x();
                        o5 = "Request \'collect the data to import\' received";
                        ((api.C3.Logger) o4).info(o5);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.j0.CollectRequisiteImportResult$f.b;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o4 = api.L.StorageImpExManagerImpl.o(o3);
                        o4 = ((api.L.ImpExFileExtensionResolver) o4).a(o2);
                        o5 = ((api.L.ImpExFileExtensionResolver$a) o4).b();
                        if (o5 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$d.$allocate();
                        o3 = ((api.L.ImpExFileExtensionResolver$a) o4).a();
                        ((api.j0.CollectRequisiteImportResult$d) o2).$init(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = o2;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o4 = api.L.StorageImpExManagerImpl.H(o3);
                        o6 = api.L.StorageImpExManagerImpl.I(o3);
                        o7 = api.L.StorageImpExManagerImpl.v(o3);
                        o7 = ((api.L.ImportTimelineTerminalsProvider) o7).b();
                        o4 = ((api.M.TimelinePointIdentificationAssistant) o4).a(o6, o2, o5, o7);
                        if (o4 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.lang.Integer) o4).intValue();
                        o5 = api.L.StorageImpExManagerImpl.v(o3);
                        o5 = ((api.L.ImportTimelineTerminalsProvider) o5).a(i4);
                        if (o5 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$e.$allocate();
                        ((api.j0.CollectRequisiteImportResult$e) o2).$init(i4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.k0.TimelineTerminal) o5).a(o2);
                        if (o2 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$c.$allocate();
                        o3 = "The Cross-Dimensional ImpEx space is not loaded";
                        ((api.j0.CollectRequisiteImportResult$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o5 = api.L.StorageImpExManagerImpl.z(o3);
                        o5 = ((api.L.ImpExMigrationManagerFactory) o5).a(o2);
                        o5 = ((api.n4.MigrationManager) o5).a();
                        i6 = (o5 instanceof api.n4.MigrationState$a$e ? 1 : 0);
                        if (i6 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$e.$allocate();
                        ((api.j0.CollectRequisiteImportResult$e) o2).$init(i4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i4 = (o5 instanceof api.n4.MigrationState$a$b ? 1 : 0);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$c.$allocate();
                        o3 = "There is no Timeline in the Migration manager";
                        ((api.j0.CollectRequisiteImportResult$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        i4 = (o5 instanceof api.n4.MigrationState$a$d ? 1 : 0);
                        if (i4 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        i4 = (o5 instanceof api.n4.MigrationState$a$a ? 1 : 0);
                        if (i4 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        o2 = api.j0.CollectRequisiteImportResult$c.$allocate();
                        o3 = "The migration is failed";
                        ((api.j0.CollectRequisiteImportResult$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        i4 = (o5 instanceof api.n4.MigrationState$a$c ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        o4 = api.L.StorageImpExManagerImpl.u(o3);
                        o4 = ((api.M.ImportAssistant) o4).a(o2);
                        o3 = api.L.StorageImpExManagerImpl.i(o3);
                        o3 = ((api.M.a) o3).b(o4);
                        o5 = api.L.Comparisons$e$a.$allocate();
                        ((api.L.Comparisons$e$a) o5).$init();
                        o3 = api.f7.q.S0(o3, o5);
                        o5 = api.j0.CollectRequisiteImportResult$b.$allocate();
                        o6 = api.j0.RequisiteForImport.$allocate();
                        o3 = api.f7.q.b1(o3);
                        ((api.j0.RequisiteForImport) o6).$init(o2, o4, o3);
                        ((api.j0.CollectRequisiteImportResult$b) o5).$init(o6);
                        o0 = o5;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        o0 = api.j0.CollectRequisiteImportResult$a.b;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    block = 24; continue;
                case 23:
                    o3 = "Unknown error occurred while collecting the data to import";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 24:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L.StorageImpExManagerImpl$e) self).a();
        return o0;
    }
}
