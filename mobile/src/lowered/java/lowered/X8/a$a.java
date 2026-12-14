package lowered.X8;

/** X8.a$a */
public final class a$a {
    /** Ljava/lang/Object; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Lt7/o; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    public int e;
    /** LX8/a; */
    public Object f;

    /** a(LX8/b;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X8.a$a) self).c;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.X8.a$a) self).b;
                    arg1 = ((api.t7.o) o0).invoke(arg1, o1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.functions.Function1.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X8.a$a) self).d;
                    o1 = ((api.X8.a$a) self).f;
                    i2 = (o0 instanceof api.U8.C ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.U8.C.class);
                    i2 = ((api.X8.a$a) self).e;
                    o1 = ((api.X8.a) o1).getContext();
                    ((api.U8.C) o0).o(i2, o3, o1);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.P8.U ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.P8.U.class);
                case 4:
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    ((api.P8.U) o3).dispose();
                case 6:
                    return;
            }
        }
    }
}
