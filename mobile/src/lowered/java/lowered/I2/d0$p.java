package lowered.I2;

/** I2.d0$p */
public final class d0$p {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.d0$p) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.d0$p) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.d0$p) self).e;
                    o0 = api.I2.d0.i(o0);
                    o1 = ((api.I2.d0$p) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.I2.d0.g(o1);
                        i2 = ((api.java.util.Set) o2).isEmpty();
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.lang.Boolean.TRUE;
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        api.I2.d0.W(o1, o2, o4, i3, o4);
                        o1 = api.I2.d0.d(o1);
                        ((api.java.util.concurrent.atomic.AtomicReference) o1).set(o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
