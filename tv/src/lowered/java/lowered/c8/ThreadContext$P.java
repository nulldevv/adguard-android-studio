package lowered.c8;

/** ThreadContext.kt (c8.P) */
public final class ThreadContext$P {
    /** Lr6/g; */
    public Object context;
    /** [Ljava/lang/Object; */
    public Object[] values;
    /** [LX7/G0; */
    public Object[] elements;
    public int d;

    /** <init>(Lr6/g;I)V */
    public static void initialize(Object self, Object context, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.c8.ThreadContext$P) self).context = context;
        context = new api.java.lang.Object[arg2];
        ((api.c8.ThreadContext$P) self).values = context;
        context = new api.X7.ThreadContextElement$G0[arg2];
        ((api.c8.ThreadContext$P) self).elements = context;
        return;
    }

    /** a(LX7/G0;Ljava/lang/Object;)V */
    public static void a(Object self, Object element, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.c8.ThreadContext$P) self).values;
        i1 = ((api.c8.ThreadContext$P) self).d;
        ((Object[]) o0)[i1] = value;
        value = ((api.c8.ThreadContext$P) self).elements;
        i0 = i1 + 1;
        ((api.c8.ThreadContext$P) self).d = i0;
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>";
        api.kotlin.jvm.internal.Intrinsics.d(element, o0);
        ((Object[]) value)[i1] = element;
        return;
    }

    /** b(Lr6/g;)V */
    public static void b(Object self, Object context) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.ThreadContext$P) self).elements;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i1 = i0 + -1;
                    o2 = ((api.c8.ThreadContext$P) self).elements;
                    o2 = ((Object[]) o2)[i0];
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o3 = ((api.c8.ThreadContext$P) self).values;
                    o0 = ((Object[]) o3)[i0];
                    ((api.X7.ThreadContextElement$G0) o2).v0(context, o0);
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
