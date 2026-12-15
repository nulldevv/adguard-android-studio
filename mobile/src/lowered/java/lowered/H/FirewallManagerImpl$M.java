package lowered.H;

/** FirewallManagerImpl.kt (H.y$M) */
public final class FirewallManagerImpl$M {
    /** LH/y; */
    public Object e;
    public int i;
    /** LH/w; */
    public Object j;

    /** <init>(LH/y;ILH/w;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$M) self).e = arg1;
        ((api.H.FirewallManagerImpl$M) self).i = arg2;
        ((api.H.FirewallManagerImpl$M) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.FirewallManagerImpl$M) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i12 = 0, i13 = 0, i14 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl$M) self).e;
                    o0 = api.H.FirewallManagerImpl.fa(o0);
                    o7 = ((api.H.FirewallManagerImpl$M) self).e;
                    i6 = ((api.H.FirewallManagerImpl$M) self).i;
                    o4 = ((api.H.FirewallManagerImpl$M) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.H.FirewallManagerImpl) o7).getNotificationsEnabled();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.H.FirewallManagerImpl.O2();
                        o1 = ((api.H.FirewallManagerImpl$d) o1).a();
                        o2 = "Don\'t show the notification since \'firewall\' notifications are disabled";
                        ((api.C3.Logger) o1).debug(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    o1 = caughtError;
                    block = 27; continue;
                case 5:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) o7).H6();
                        o2 = api.java.lang.Integer.valueOf(i6);
                        o2 = ((api.java.util.Map) o1).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.H.FirewallNotificationRule.class);
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i2 = ((api.z1.PersistedFirewallNotificationRule) o2).getNotificationEnabled();
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o2 = api.H.FirewallManagerImpl.O2();
                        o2 = ((api.H.FirewallManagerImpl$d) o2).a();
                        o3 = api.java.lang.Integer.valueOf(i6);
                        o1 = ((api.java.util.Map) o1).get(o3);
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Don\'t show the notification since \'firewall\' notifications for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o1);
                        o1 = " are disabled";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o2).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    try {
                        o8 = api.H.FirewallManagerImpl$e.$allocate();
                        i1 = ((api.H.FirewallStrategies$w) o4).b();
                        ((api.H.FirewallManagerImpl$e) o8).$init(i6, i1);
                        o1 = api.H.FirewallManagerImpl.fa(o7);
                        i1 = ((api.java.util.Map) o1).containsKey(o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    try {
                        o1 = api.H.FirewallManagerImpl.c2(o7);
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.h.AppsProvider) o1).a(i2);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                        i3 = ((api.h.AppsProvider$d) o3).c();
                        if (i3 != i6) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                        if (o2 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        o1 = ((api.h.AppsProvider$d) o2).a();
                        o2 = ((api.h.AppsProvider$d) o2).b();
                        o1 = api.e7.Tuples$t.a(o1, o2);
                        if (o1 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        o2 = ((api.e7.Tuples$n) o1).a();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        o1 = ((api.e7.Tuples$n) o1).b();
                        o5 = o1;
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        o1 = api.H.FirewallManagerImpl.fa(o7);
                        o2 = api.H.FirewallManagerImpl$f.b;
                        ((api.java.util.Map) o1).put(o8, o2);
                        o11 = api.H.FirewallManagerImpl$M$a.$allocate();
                        o1 = o11;
                        o2 = o7;
                        ((api.H.FirewallManagerImpl$M$a) o1).$init(o2, o3, o4, o5, i6);
                        o9 = api.H.FirewallManagerImpl.T9(o7);
                        o10 = api.G0.ChannelInfo.Firewall;
                        i13 = 4;
                        i14 = 0;
                        o14 = null;
                        i12 = 0;
                        o12 = null;
                        o1 = api.S4.NotificationManager$a.b(o9, o10, o11, o12, i13, o14);
                        o2 = api.H.FirewallManagerImpl.fa(o7);
                        ((api.java.util.Map) o2).put(o8, o1);
                        o2 = api.H.FirewallManagerImpl.fa(o7);
                        i2 = ((api.java.util.HashMap) o2).size();
                        i3 = 2;
                        if (i2 != i3) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        o2 = api.H.FirewallManagerImpl.fa(o7);
                        o3 = api.H.FirewallManagerImpl$M$b.$allocate();
                        ((api.H.FirewallManagerImpl$M$b) o3).$init(o1);
                        o1 = api.x3.MapExtensions.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    bridge.Runtime.unlock(o0);
                    return;
                case 23:
                    try {
                        o2 = api.H.FirewallManagerImpl.T9(o7);
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.S4.NotificationId.class);
                        ((api.S4.BaseNotificationManager) o2).A(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 24:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 25:
                    bridge.Runtime.unlock(o0);
                    return;
                case 26:
                    bridge.Runtime.unlock(o0);
                    return;
                case 27:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
