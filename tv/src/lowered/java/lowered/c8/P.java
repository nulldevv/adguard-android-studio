package lowered.c8;

/** c8.P */
public final class P {
    /** Lr6/g; */
    public Object a;
    /** [Ljava/lang/Object; */
    public Object[] b;
    /** [LX7/G0; */
    public Object[] c;
    public int d;

    /** <init>(Lr6/g;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.c8.P) self).a = arg1;
        arg1 = new api.java.lang.Object[arg2];
        ((api.c8.P) self).b = arg1;
        arg1 = new api.X7.G0[arg2];
        ((api.c8.P) self).c = arg1;
        return;
    }

    /** a(LX7/G0;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.c8.P) self).b;
        i1 = ((api.c8.P) self).d;
        ((Object[]) o0)[i1] = arg2;
        arg2 = ((api.c8.P) self).c;
        i0 = i1 + 1;
        ((api.c8.P) self).d = i0;
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>";
        api.kotlin.jvm.internal.p.d(arg1, o0);
        ((Object[]) arg2)[i1] = arg1;
        return;
    }

    /** b(Lr6/g;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.P) self).c;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i1 = i0 + -1;
                    o2 = ((api.c8.P) self).c;
                    o2 = ((Object[]) o2)[i0];
                    api.kotlin.jvm.internal.p.c(o2);
                    o3 = ((api.c8.P) self).b;
                    o0 = ((Object[]) o3)[i0];
                    ((api.X7.G0) o2).v0(arg1, o0);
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
