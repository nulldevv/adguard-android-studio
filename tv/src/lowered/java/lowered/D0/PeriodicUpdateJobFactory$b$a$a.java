package lowered.D0;

/** PeriodicUpdateJobFactory.kt (D0.a$b$a$a) */
public final class PeriodicUpdateJobFactory$b$a$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** LD0/a$a; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function1;LD0/a$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.D0.PeriodicUpdateJobFactory$b$a$a) self).e = arg1;
        ((api.D0.PeriodicUpdateJobFactory$b$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LP2/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.i.ApplicationUpdateManager$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.i.ApplicationUpdateManager$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    o1 = api.i.ApplicationUpdateManager$b$b.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i1 = (arg1 instanceof api.i.ApplicationUpdateManager$b$a ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.i.ApplicationUpdateManager$b$a.class);
                    arg1 = ((api.i.ApplicationUpdateManager$b$a) arg1).a();
                    o1 = api.i.ApplicationUpdateManager$d$a.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    o0 = api.i.ApplicationUpdateManager$d$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = i1;
                    block = 15; continue;
                case 12:
                    i0 = (arg1 instanceof api.i.ApplicationUpdateManager$d$c ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.D0.PeriodicUpdateJobFactory$b$a$a) self).i;
                    arg1 = bridge.Runtime.cast(arg1, api.i.ApplicationUpdateManager$d$c.class);
                    arg1 = ((api.i.ApplicationUpdateManager$d$c) arg1).a();
                    arg1 = ((api.i.AppBackendUpdateInfo) arg1).c();
                    if (arg1 == null) { block = 11; continue; }
                case 14:
                    ((api.D0.PeriodicUpdateJobFactory$a) o0).f(arg1);
                    block = 11; continue;
                case 15:
                    arg1 = ((api.D0.PeriodicUpdateJobFactory$b$a$a) self).e;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    return;
                case 16:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P2.UpdateState.class);
        ((api.D0.PeriodicUpdateJobFactory$b$a$a) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
