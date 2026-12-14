package lowered.X7;

/** X7.u0$c */
public final class u0$c {
    /** LX7/u0; */
    public Object d;
    /** Ljava/lang/Object; */
    public Object e;

    /** <init>(Lc8/q;LX7/u0;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.X7.u0$c) self).d = arg2;
        ((api.X7.u0$c) self).e = arg3;
        ((api.c8.q$a) self).$init(arg1);
        return;
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c8.q.class);
        arg1 = ((api.X7.u0$c) self).f(arg1);
        return arg1;
    }

    /** f(Lc8/q;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.X7.u0$c) self).d;
                    arg1 = ((api.X7.u0) arg1).R();
                    o0 = ((api.X7.u0$c) self).e;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.c8.p.a();
                case 3:
                    return arg1;
            }
        }
    }
}
