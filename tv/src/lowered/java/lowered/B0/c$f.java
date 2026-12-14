package lowered.B0;

/** B0.c$f */
public final class c$f {
    /** LF2/n; */
    public Object e;
    /** LB6/a; */
    public Object i;
    /** LB6/a; */
    public Object j;

    /** <init>(LF2/n;LB6/a;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.B0.c$f) self).e = arg1;
        ((api.B0.c$f) self).i = arg2;
        ((api.B0.c$f) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.B0.c$f) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B0.c$f) self).e;
                    o1 = ((api.B0.c$f) self).i;
                    o2 = ((api.B0.c$f) self).j;
                case 1:
                    try {
                        ((api.B6.a) o2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o1 = ((api.B6.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.F2.n) o0).error(o1, o2);
                case 4:
                    return;
            }
        }
    }
}
