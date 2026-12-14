package lowered.g6;

/** g6.i */
public final class i {

    /** <init>(Ljava/lang/Runnable;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.g6.a) self).$init(arg1, arg2);
        return;
    }

    /** c()Ljava/lang/Void; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.g6.a) self).j = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.g6.a) self).e;
                        ((api.java.lang.Runnable) o1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.g6.a.k;
                        ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o1);
                        ((api.g6.a) self).j = o0;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        o2 = api.g6.a.k;
                        ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o2);
                        ((api.g6.a) self).j = o0;
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    api.j6.a.k(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g6.i) self).c();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g6.a) self).$parent$$toString();
        return o0;
    }
}
