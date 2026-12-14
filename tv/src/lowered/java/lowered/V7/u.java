package lowered.V7;

/** V7.u */
public final class u {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.V7.t) self).$init();
        return;
    }

    /** i(Ljava/lang/StringBuilder;[Ljava/lang/String;)Ljava/lang/StringBuilder; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }
}
