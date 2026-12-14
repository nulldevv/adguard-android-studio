package lowered.T2;

/** T2.g$b$b$g */
public final class g$b$b$g {
    /** LH0/a; */
    public Object d;
    /** LG/r; */
    public Object e;

    /** <init>(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "label";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.T2.g$b$b) self).$init(arg1, iA2, arg3);
                    ((api.T2.g$b$b$g) self).d = arg4;
                    ((api.T2.g$b$b$g) self).e = arg5;
                    return;
            }
        }
    }

    /** d()LH0/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.g$b$b$g) self).d;
        return o0;
    }

    /** e()LG/r; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.g$b$b$g) self).e;
        return o0;
    }
}
