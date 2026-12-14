package lowered.H;

/** H.B$a */
public final class B$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.H.B$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H.B$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LH/B; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.H.B.$allocate();
                    o1 = "internetOnCellularIsAllowed";
                    o1 = ((api.c4.a) arg1).g(o1);
                    i2 = 1;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    o1 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
                    o1 = ((api.c4.a) arg1).g(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i4 = i1;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    o1 = "internetOnWiFiIsAllowed";
                    o1 = ((api.c4.a) arg1).g(o1);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i5 = i1;
                    block = 9; continue;
                case 8:
                    i5 = i2;
                case 9:
                    o1 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
                    o1 = ((api.c4.a) arg1).g(o1);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i6 = i1;
                    block = 12; continue;
                case 11:
                    i6 = i2;
                case 12:
                    o1 = "internetRoamingState";
                    arg1 = ((api.c4.a) arg1).g(o1);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 15; continue;
                case 14:
                    iA1 = i2;
                case 15:
                    o1 = o0;
                    i2 = i3;
                    i3 = i4;
                    i4 = i5;
                    i5 = i6;
                    i6 = iA1;
                    ((api.H.B) o1).$init(i2, i3, i4, i5, i6);
                    return o0;
            }
        }
    }
}
