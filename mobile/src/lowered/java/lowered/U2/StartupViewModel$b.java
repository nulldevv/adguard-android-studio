package lowered.U2;

/** StartupViewModel.kt (U2.b$b) */
public final class StartupViewModel$b {
    /** LU2/b; */
    public Object e;

    /** <init>(LU2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.U2.StartupViewModel$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.U2.StartupViewModel$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U2.StartupViewModel$b) self).e;
                    i1 = 0;
                    o1 = null;
                    api.U2.StartupViewModel.i(o0, o1);
                    o0 = ((api.U2.StartupViewModel$b) self).e;
                    i2 = 0;
                    o2 = null;
                    api.U2.StartupViewModel.j(o0, i2);
                    o0 = api.U2.StartupViewModel.c();
                    o2 = ((api.U2.StartupViewModel$b) self).e;
                case 1:
                    try {
                        o2 = api.U2.StartupViewModel.d(o2);
                        o2 = ((api.t7.Functions$a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.n4.MigrationManager.class);
                        o0 = ((api.n4.MigrationManager) o2).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = "Failed to read the migration state";
                    ((api.C3.Logger) o0).error(o3, o2);
                    o0 = o1;
                case 4:
                    o2 = api.U2.StartupViewModel.c();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o3 = ((api.n4.MigrationState) o0).a();
                    block = 7; continue;
                case 6:
                    o3 = o1;
                case 7:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Migration state before waiting: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).info(o3);
                    i0 = (o0 instanceof api.n4.MigrationState$a ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.U2.StartupViewModel$b) self).e;
                    o2 = api.U2.StartupStep$b.a;
                    api.U2.StartupViewModel.g(o0, o2);
                case 9:
                    o0 = api.U2.StartupViewModel.c();
                    o2 = ((api.U2.StartupViewModel$b) self).e;
                case 10:
                    try {
                        o3 = api.U2.StartupViewModel.b(o2);
                        ((api.v1.ApplicationSpawnAwaiter) o3).a();
                        o2 = api.U2.StartupViewModel.d(o2);
                        o2 = ((api.t7.Functions$a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.n4.MigrationManager.class);
                        o0 = ((api.n4.MigrationManager) o2).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    o2 = caughtError;
                    o3 = "The migration failed to produce an outcome";
                    ((api.C3.Logger) o0).error(o3, o2);
                    o0 = o1;
                case 13:
                    o2 = api.U2.StartupViewModel.c();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.n4.MigrationState) o0).a();
                case 15:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Migration resolved: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).info(o1);
                    o1 = ((api.U2.StartupViewModel$b) self).e;
                    o0 = api.U2.StartupViewModel.a(o1, o0);
                    api.U2.StartupViewModel.g(o1, o0);
                    return;
            }
        }
    }
}
