package lowered.U2;

/** StartupViewModel.kt (U2.b$c) */
public final class StartupViewModel$c {
    /** LU2/b; */
    public Object e;

    /** <init>(LU2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.U2.StartupViewModel$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.U2.StartupViewModel$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U2.StartupViewModel$c) self).e;
                    i0 = api.U2.StartupViewModel.f(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.U2.StartupViewModel.c();
                    o1 = ((api.U2.StartupViewModel$c) self).e;
                case 2:
                    try {
                        o2 = api.U2.StartupViewModel.e(o1);
                        o2 = ((api.t7.Functions$a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.r0.MigrationOutcomeKeeper.class);
                        ((api.r0.MigrationOutcomeKeeper) o2).b();
                        i2 = 0;
                        o2 = null;
                        api.U2.StartupViewModel.k(o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "Failed to retire the migration receipt";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 5:
                    o0 = ((api.U2.StartupViewModel$c) self).e;
                    o1 = api.U2.StartupViewModel.h(o0);
                    api.U2.StartupViewModel.g(o0, o1);
                    return;
            }
        }
    }
}
