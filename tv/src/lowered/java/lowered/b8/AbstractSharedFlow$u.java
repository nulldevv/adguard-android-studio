package lowered.b8;

/** AbstractSharedFlow.kt (b8.u) */
public final class AbstractSharedFlow$u {

    /** V()Ljava/lang/Integer; */
    public static Object getValue2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.a8.SharedFlow$t) self).getLastReplayedLocked();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o0 = api.java.lang.Integer.valueOf(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** W(I)Z */
    public static int W(Object self, int delta) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.a8.SharedFlow$t) self).getLastReplayedLocked();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                        i0 = ((api.java.lang.Number) o0).intValue();
                        i0 = i0 + delta;
                        oA1 = api.java.lang.Integer.valueOf(i0);
                        delta = ((api.a8.SharedFlow$t) self).a(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return delta;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b8.AbstractSharedFlow$u) self).getValue();
        return o0;
    }
}
