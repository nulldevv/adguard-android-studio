package lowered.J0;

/** PeriodicUpdateJobFactory.kt (J0.a$d$a$a) */
public final class PeriodicUpdateJobFactory$d$a$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.J0.PeriodicUpdateJobFactory$d$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM3/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.h.CRLiteManager$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.h.CRLiteManager$c.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = (arg1 instanceof api.h.CRLiteManager$c$b ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = (arg1 instanceof api.h.CRLiteManager$c$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.h.CRLiteManager$c$a.class);
                    arg1 = ((api.h.CRLiteManager$c$a) arg1).getCrLiteDBUpdate();
                    iA1 = (arg1 instanceof api.h.CRLiteManager$b$a ? 1 : 0);
                    if (iA1 != 0) { block = 9; continue; }
                case 7:
                    i1 = 1;
                    block = 9; continue;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.J0.PeriodicUpdateJobFactory$d$a$a) self).e;
                    o0 = api.java.lang.Boolean.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    return;
                case 10:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M3.UpdateState.class);
        ((api.J0.PeriodicUpdateJobFactory$d$a$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
