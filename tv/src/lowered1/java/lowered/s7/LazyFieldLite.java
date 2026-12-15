package lowered.s7;

/** LazyFieldLite.java (s7.m) */
public final class LazyFieldLite {
    /** Ls7/d; */
    public Object a;
    /** Ls7/g; */
    public Object b;
    public volatile boolean c;
    /** Ls7/q; */
    public volatile Object d;

    /** a(Ls7/q;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.LazyFieldLite) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.s7.LazyFieldLite) self).d;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    try {
                        o0 = ((api.s7.LazyFieldLite) self).a;
                        if (o0 == null) { block = 9; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.s7.MessageLite) arg1).e();
                        o0 = ((api.s7.LazyFieldLite) self).a;
                        o1 = ((api.s7.LazyFieldLite) self).b;
                        arg1 = ((api.s7.Parser) arg1).c(o0, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.s7.MessageLite.class);
                        ((api.s7.LazyFieldLite) self).d = arg1;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.s7.LazyFieldLite) self).d = arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.LazyFieldLite) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.s7.LazyFieldLite) self).d;
                    i0 = ((api.s7.MessageLite) o0).c();
                    return i0;
                case 2:
                    o0 = ((api.s7.LazyFieldLite) self).a;
                    i0 = ((api.s7.ByteString) o0).size();
                    return i0;
            }
        }
    }

    /** c(Ls7/q;)Ls7/q; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.s7.LazyFieldLite) self).a(arg1);
        arg1 = ((api.s7.LazyFieldLite) self).d;
        return arg1;
    }

    /** d(Ls7/q;)Ls7/q; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.s7.LazyFieldLite) self).d;
        ((api.s7.LazyFieldLite) self).d = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.s7.LazyFieldLite) self).a = arg1;
        iA1 = 1;
        ((api.s7.LazyFieldLite) self).c = iA1;
        return o0;
    }
}
