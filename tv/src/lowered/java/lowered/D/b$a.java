package lowered.D;

/** D.b$a */
public final class b$a {
    /** LD/b; */
    public Object e;

    /** <init>(LD/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D.b$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.D.b$a) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.D.b$a) self).e;
                        o1 = api.D.b$e.values();
                        i2 = java.lang.reflect.Array.getLength(o1);
                        o1 = api.java.util.Arrays.copyOf$2(o1, i2);
                        o1 = bridge.Runtime.cast(o1, api.D.b$e[].class);
                        api.D.b.b(o0, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.D.b.e();
                    o2 = "Failed to apply default exclusions during initialization";
                    ((api.F2.n) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
