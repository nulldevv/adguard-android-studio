package lowered.K2;

/** K2.g$b */
public final class g$b {
    /** LK2/g; */
    public Object e;

    /** <init>(LK2/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.K2.g$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.g$b) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.g$b) self).e;
                    o0 = ((api.K2.d) o0).k();
                    o1 = ((api.K2.g$b) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.K2.d) o1).f();
                        o2 = api.K2.g.u(o1);
                        o2 = ((api.C5.b) o2).a();
                        o2 = bridge.Runtime.cast(o2, api.K2.h$c.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o3 = api.K2.g.s(o1);
                        ((api.C5.b) o3).e(o2);
                        o2 = ((api.K2.g) o1).F();
                        o1 = api.K2.g.s(o1);
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
