package lowered.o2;

/** o2.a0$k */
public final class a0$k {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.a0$k) self).e = arg1;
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
                    oA1 = ((api.o2.a0$k) self).e;
                    oA1 = api.o2.a0.i(oA1);
                    arg1 = ((api.y.c) oA1).d2();
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.o2.a0$k) self).e;
                    oA1 = api.o2.a0.n(oA1);
                    arg1 = ((api.Y0.c) oA1).s0();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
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
        arg1 = ((api.o2.a0$k) self).a(iA1);
        return arg1;
    }
}
