package lowered.R8;

/** BufferedChannel.kt (R8.b$d) */
public final class BufferedChannel$d {
    /** Ljava/lang/Object; */
    public Object e;
    /** LR8/b; */
    public Object i;
    public int j;

    /** <init>(LR8/b;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.R8.BufferedChannel$d) self).i = arg1;
        ((api.l7.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.R8.BufferedChannel$d) self).e = arg1;
                    iA1 = ((api.R8.BufferedChannel$d) self).j;
                    i0 = -2147483648;
                    iA1 = iA1 | i0;
                    ((api.R8.BufferedChannel$d) self).j = iA1;
                    arg1 = ((api.R8.BufferedChannel$d) self).i;
                    arg1 = api.R8.b.p0(arg1, self);
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.R8.Channel$h.b(arg1);
                    return arg1;
            }
        }
    }
}
