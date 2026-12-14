package lowered.o2;

/** o2.s$e */
public final class s$e {
    /** Lo2/s; */
    public Object e;

    /** <init>(Lo2/s;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.s$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Z)LX4/a; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.o2.s$e) self).e;
                    oA1 = api.o2.s.f(oA1);
                    oA1 = ((api.K0.a) oA1).cb();
                    arg1 = api.M0.a.a(oA1);
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.o2.s$e) self).e;
                    oA1 = api.o2.s.d(oA1);
                    arg1 = ((api.C.d) oA1).V0();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = api.X4.a.Normal;
                    block = 4; continue;
                case 3:
                    oA1 = api.X4.a.GrayedOut;
                case 4:
                    return oA1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        arg1 = ((api.o2.s$e) self).a(iA1);
        return arg1;
    }
}
