package lowered.H;

/** FirewallManagerImpl.kt (H.y$y) */
public final class FirewallManagerImpl$y {
    /** LH/y; */
    public Object e;
    /** LT0/i; */
    public Object i;

    /** <init>(LH/y;LT0/i;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$y) self).e = arg1;
        ((api.H.FirewallManagerImpl$y) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.FirewallManagerImpl$y) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl$y) self).e;
                    o0 = api.H.FirewallManagerImpl.fa(o0);
                    o1 = ((api.H.FirewallManagerImpl$y) self).i;
                    o2 = ((api.H.FirewallManagerImpl$y) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.T0.StateInfo) o1).f();
                        o3 = api.H.FirewallManagerImpl$y$a.a;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i1 = ((int[]) o3)[i1];
                        i3 = 1;
                        if (i1 == i3) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i3 = 2;
                        if (i1 == i3) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = api.H.FirewallManagerImpl.fa(o2);
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                        o3 = ((api.java.util.Map$Entry) o3).getValue();
                        o3 = bridge.Runtime.cast(o3, api.S4.NotificationId.class);
                        o4 = api.H.FirewallManagerImpl.T9(o2);
                        ((api.S4.BaseNotificationManager) o4).k(o3);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = api.H.FirewallManagerImpl.fa(o2);
                        ((api.java.util.HashMap) o1).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
