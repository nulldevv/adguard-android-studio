package lowered.Z7;

/** BufferedChannel.kt (Z7.b$e) */
public final class BufferedChannel$e {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    public int j;
    public long k;
    /** Ljava/lang/Object; */
    public Object l;
    /** LZ7/b; */
    public Object m;
    public int n;

    /** <init>(LZ7/b;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Z7.BufferedChannel$e) self).m = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z7.BufferedChannel$e) self).l = arg1;
                    iA1 = ((api.Z7.BufferedChannel$e) self).n;
                    i0 = -2147483648;
                    iA1 = iA1 | i0;
                    ((api.Z7.BufferedChannel$e) self).n = iA1;
                    o0 = ((api.Z7.BufferedChannel$e) self).m;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    i1 = 0;
                    o1 = null;
                    o5 = self;
                    arg1 = api.Z7.b.u(o0, o1, i2, l3, o5);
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
