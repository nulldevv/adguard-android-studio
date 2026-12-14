package lowered.o2;

/** o2.i0$h */
public final class i0$h {
    /** Lo2/i0; */
    public Object e;

    /** <init>(Lo2/i0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.i0$h) self).e = arg1;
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
                    oA1 = ((api.o2.i0$h) self).e;
                    oA1 = api.o2.i0.d(oA1);
                    arg1 = ((api.I0.d) oA1).f0();
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.o2.i0$h) self).e;
                    oA1 = api.o2.i0.c(oA1);
                    arg1 = ((api.n0.b) oA1).A8();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    oA1 = api.X4.b.j(arg1);
                    return oA1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        arg1 = ((api.o2.i0$h) self).a(iA1);
        return arg1;
    }
}
