package lowered.U8;

/** U8.P */
public final class P {
    /** Lj7/g; */
    public Object a;
    /** [Ljava/lang/Object; */
    public Object[] b;
    /** [LP8/G0; */
    public Object[] c;
    public int d;

    /** <init>(Lj7/g;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.U8.P) self).a = arg1;
        arg1 = new api.java.lang.Object[arg2];
        ((api.U8.P) self).b = arg1;
        arg1 = new api.P8.G0[arg2];
        ((api.U8.P) self).c = arg1;
        return;
    }

    /** a(LP8/G0;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.U8.P) self).b;
        i1 = ((api.U8.P) self).d;
        ((Object[]) o0)[i1] = arg2;
        arg2 = ((api.U8.P) self).c;
        i0 = i1 + 1;
        ((api.U8.P) self).d = i0;
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        ((Object[]) arg2)[i1] = arg1;
        return;
    }

    /** b(Lj7/g;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.P) self).c;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i1 = i0 + -1;
                    o2 = ((api.U8.P) self).c;
                    o2 = ((Object[]) o2)[i0];
                    api.kotlin.jvm.internal.p.d(o2);
                    o3 = ((api.U8.P) self).b;
                    o0 = ((Object[]) o3)[i0];
                    ((api.P8.G0) o2).s0(arg1, o0);
                    if (i1 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = i1;
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }
}
