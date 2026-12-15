package lowered.Z7;

/** BufferedChannel.kt (Z7.b$d) */
public final class BufferedChannel$d {
    /** Ljava/lang/Object; */
    public Object e;
    /** LZ7/b; */
    public Object i;
    public int j;

    /** <init>(LZ7/b;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Z7.BufferedChannel$d) self).i = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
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
                    ((api.Z7.BufferedChannel$d) self).e = arg1;
                    iA1 = ((api.Z7.BufferedChannel$d) self).j;
                    i0 = -2147483648;
                    iA1 = iA1 | i0;
                    ((api.Z7.BufferedChannel$d) self).j = iA1;
                    arg1 = ((api.Z7.BufferedChannel$d) self).i;
                    arg1 = api.Z7.b.p0(arg1, self);
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.Z7.Channel$h.b(arg1);
                    return arg1;
            }
        }
    }
}
