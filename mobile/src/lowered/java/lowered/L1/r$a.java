package lowered.L1;

/** L1.r$a */
public final class r$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L1.r$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L1.r$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LL1/r; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "internetOnCellularIsAllowed";
                    o0 = ((api.c4.a) arg1).g(o0);
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i4 = i0;
                    block = 6; continue;
                case 5:
                    i4 = i1;
                case 6:
                    o0 = "internetOnWiFiIsAllowed";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i5 = i0;
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i6 = i0;
                    block = 12; continue;
                case 11:
                    i6 = i1;
                case 12:
                    o0 = "internetRoamingState";
                    arg1 = ((api.c4.a) arg1).g(o0);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 14:
                    i7 = i1;
                    arg1 = api.L1.r.$allocate();
                    o2 = arg1;
                    ((api.L1.r) o2).$init(i3, i4, i5, i6, i7);
                    return arg1;
            }
        }
    }
}
