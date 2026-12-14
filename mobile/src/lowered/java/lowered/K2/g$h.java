package lowered.K2;

/** K2.g$h */
public final class g$h {
    /** LK2/g; */
    public Object e;

    /** <init>(LK2/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.K2.g$h) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.g$h) self).invoke();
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
                    o0 = ((api.K2.g$h) self).e;
                    o0 = ((api.K2.d) o0).k();
                    o1 = ((api.K2.g$h) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.K2.g.s(o1);
                        o3 = api.K2.h$e.a;
                        ((api.C5.b) o2).e(o3);
                        o2 = ((api.K2.g) o1).F();
                        o1 = api.K2.g.s(o1);
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
