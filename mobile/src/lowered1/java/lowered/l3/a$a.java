package lowered.l3;

/** l3.a$a */
public final class a$a {
    /** Ll3/a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.l3.a$a.$allocate();
        ((api.l3.a$a) o0).$init();
        api.l3.a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lock";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        arg2 = ((api.t7.a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(arg1);
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.t7.a.class);
        arg1 = ((api.l3.a$a) self).a(arg1, arg2);
        return arg1;
    }
}
