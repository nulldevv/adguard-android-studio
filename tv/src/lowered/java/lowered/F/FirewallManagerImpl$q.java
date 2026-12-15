package lowered.F;

/** FirewallManagerImpl.kt (F.y$q) */
public final class FirewallManagerImpl$q {
    /** LF/y; */
    public Object e;
    public int i;

    /** <init>(LF/y;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.F.FirewallManagerImpl$q) self).e = arg1;
        ((api.F.FirewallManagerImpl$q) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.F.FirewallManagerImpl$q) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl$q) self).e;
                    o0 = api.F.FirewallManagerImpl.c2(o0);
                    o1 = ((api.F.FirewallManagerImpl$q) self).e;
                    i2 = ((api.F.FirewallManagerImpl$q) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.F.FirewallManagerImpl.c2(o1);
                        o4 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o4).$init();
                        o3 = ((api.java.util.Map) o3).entrySet();
                        o3 = ((api.java.util.Set) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i5 = ((api.java.util.Iterator) o3).hasNext();
                        if (i5 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o5 = ((api.java.util.Iterator) o3).next();
                        o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                        o6 = ((api.java.util.Map$Entry) o5).getValue();
                        o6 = bridge.Runtime.cast(o6, api.P3.NotificationId.class);
                        i6 = ((api.P3.NotificationId) o6).a();
                        if (i6 != i2) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o6 = ((api.java.util.Map$Entry) o5).getKey();
                        o5 = ((api.java.util.Map$Entry) o5).getValue();
                        ((api.java.util.Map) o4).put(o6, o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Map) o4).entrySet();
                        o2 = ((api.java.util.Set) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                        o3 = ((api.java.util.Map$Entry) o3).getKey();
                        o3 = bridge.Runtime.cast(o3, api.F.FirewallManagerImpl$e.class);
                        o4 = api.F.FirewallManagerImpl.c2(o1);
                        ((api.java.util.HashMap) o4).remove(o3);
                        o3 = api.F.FirewallManagerImpl.c2(o1);
                        i3 = ((api.java.util.HashMap) o3).size();
                        i4 = 1;
                        if (i3 != i4) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o3 = api.F.FirewallManagerImpl.c2(o1);
                        o3 = ((api.java.util.HashMap) o3).values();
                        o4 = "<get-values>(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                        o3 = api.n6.q.n0(o3);
                        o3 = bridge.Runtime.cast(o3, api.P3.NotificationId.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o3);
                        o4 = api.F.FirewallManagerImpl.b2(o1);
                        ((api.P3.BaseNotificationManager) o4).A(o3);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o0);
                    return;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
