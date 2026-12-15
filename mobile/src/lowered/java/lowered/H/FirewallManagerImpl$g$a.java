package lowered.H;

/** FirewallManagerImpl.kt (H.y$g$a) */
public final class FirewallManagerImpl$g$a {
    /** LH/y$g; */
    public Object e;
    /** Le7/n; */
    public Object i;
    /** LH/y; */
    public Object j;

    /** <init>(LH/y$g;Le7/n;LH/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$g$a) self).e = arg1;
        ((api.H.FirewallManagerImpl$g$a) self).i = arg2;
        ((api.H.FirewallManagerImpl$g$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.FirewallManagerImpl$g$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl$g$a) self).e;
                    o0 = ((api.H.FirewallManagerImpl$g) o0).getApps();
                    o1 = ((api.H.FirewallManagerImpl$g$a) self).e;
                    o2 = ((api.H.FirewallManagerImpl$g$a) self).i;
                    o3 = ((api.H.FirewallManagerImpl$g$a) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o4 = ((api.H.FirewallManagerImpl$g) o1).getApps();
                        i4 = ((api.java.util.HashSet) o4).contains(o2);
                        if (i4 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o3 = api.H.FirewallManagerImpl.xb(o3);
                        o4 = ((api.e7.Tuples$n) o2).c();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        i3 = ((api.Q0.ProcessManager) o3).a(o4);
                        if (i3 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o3 = api.H.FirewallManagerImpl.O2();
                        o3 = ((api.H.FirewallManagerImpl$d) o3).a();
                        o4 = ((api.e7.Tuples$n) o2).c();
                        o5 = ((api.e7.Tuples$n) o2).d();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "Application ";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append$2(o4);
                        o4 = " with uid ";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        ((api.java.lang.StringBuilder) o6).append$2(o5);
                        o4 = " is not foreground anymore";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.C3.Logger) o3).debug(o4);
                        o1 = ((api.H.FirewallManagerImpl$g) o1).getApps();
                        ((api.java.util.HashSet) o1).remove(o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o3 = api.H.FirewallManagerImpl.O2();
                        o3 = ((api.H.FirewallManagerImpl$d) o3).a();
                        o4 = ((api.e7.Tuples$n) o2).c();
                        o5 = ((api.e7.Tuples$n) o2).d();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "Application ";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append$2(o4);
                        o4 = " with uid ";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        ((api.java.lang.StringBuilder) o6).append$2(o5);
                        o4 = " is still foreground, reschedule \'foreground state\' check";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.C3.Logger) o3).debug(o4);
                        l3 = 10000L;
                        api.H.FirewallManagerImpl$g.a(o1, o2, l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
