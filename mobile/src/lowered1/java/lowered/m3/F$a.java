package lowered.m3;

/** m3.F$a */
public final class F$a {
    /** Lt7/a; */
    public Object e;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.m3.F$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.F$a) self).e;
                case 1:
                    try {
                        o0 = ((api.t7.a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    api.m3.G.d(o0);
                    o0 = api.m3.G.b(o0);
                    throw (Throwable) o0;
            }
        }
    }
}
