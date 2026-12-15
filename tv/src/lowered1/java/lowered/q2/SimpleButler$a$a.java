package lowered.q2;

/** SimpleButler.kt (q2.d$a$a) */
public final class SimpleButler$a$a {
    /** LB6/a; */
    public Object e;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.q2.SimpleButler$a$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.q2.SimpleButler$a$a) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = api.q2.SimpleButler.f();
                    o1 = ((api.q2.SimpleButler$a$a) self).e;
                case 1:
                    try {
                        ((api.B6.Functions$a) o1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Error occurred while method running safe, custom message: Error occurred while data processing in the simple butler";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 4:
                    return;
            }
        }
    }
}
