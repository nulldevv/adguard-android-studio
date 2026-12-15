package lowered.F;

/** FirewallManagerImpl.kt (F.y$p) */
public final class FirewallManagerImpl$p {
    /** LF/y; */
    public Object e;
    /** LN0/i; */
    public Object i;

    /** <init>(LF/y;LN0/i;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.F.FirewallManagerImpl$p) self).e = arg1;
        ((api.F.FirewallManagerImpl$p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.F.FirewallManagerImpl$p) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = ((api.F.FirewallManagerImpl$p) self).e;
                    o0 = api.F.FirewallManagerImpl.c2(o0);
                    o1 = ((api.F.FirewallManagerImpl$p) self).i;
                    o2 = ((api.F.FirewallManagerImpl$p) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.N0.StateInfo) o1).f();
                        o3 = api.F.FirewallManagerImpl$p$a.a;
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
                        o1 = api.F.FirewallManagerImpl.c2(o2);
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
                        o3 = bridge.Runtime.cast(o3, api.P3.NotificationId.class);
                        o4 = api.F.FirewallManagerImpl.b2(o2);
                        ((api.P3.BaseNotificationManager) o4).k(o3);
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
                        o1 = api.F.FirewallManagerImpl.c2(o2);
                        ((api.java.util.HashMap) o1).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o1 = api.m6.Unit.a;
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
