package lowered.L1;

/** L1.B$a */
public final class B$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L1.B$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L1.B$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LL1/B; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageNames";
                    o1 = api.L1.B$a$a.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = o0;
                    block = 4; continue;
                case 3:
                    o0 = api.f7.q.m();
                    block = 2; continue;
                case 4:
                    o0 = "internetOnCellularIsAllowed";
                    o3 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
                    o4 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnWiFiIsAllowed";
                    o5 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
                    o6 = ((api.c4.a) arg1).g(o0);
                    o0 = "internetRoamingState";
                    o7 = ((api.c4.a) arg1).g(o0);
                    arg1 = api.L1.B.$allocate();
                    o1 = arg1;
                    ((api.L1.B) o1).$init(o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }
}
