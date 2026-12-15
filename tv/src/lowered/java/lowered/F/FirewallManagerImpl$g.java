package lowered.F;

/** FirewallManagerImpl.kt (F.y$g) */
public final class FirewallManagerImpl$g {
    /** Ljava/util/HashSet; */
    public Object apps;
    /** LF/y; */
    public Object b;

    /** <init>(LF/y;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.F.FirewallManagerImpl$g) self).b = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.F.FirewallManagerImpl$g) self).apps = arg1;
        return;
    }

    /** a(LF/y$g;Lm6/n;J)V */
    public static void a(Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.F.FirewallManagerImpl$g) arg1).e(arg2, arg3);
        return;
    }

    /** b(Ljava/lang/String;I)V */
    public static void b(Object self, Object packageName, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
                    o0 = ((api.F.FirewallManagerImpl$g) self).apps;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.F.FirewallManagerImpl$g) self).apps;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n.class);
                        o3 = ((api.m6.Tuples$n) o3).c();
                        i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, packageName);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        packageName = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o2 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = api.F.FirewallManagerImpl.V1();
                        o1 = ((api.F.FirewallManagerImpl$d) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Adding app ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(packageName);
                        o3 = " with uid ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        o3 = " to the temporary allowed apps";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).debug(o2);
                        o1 = ((api.F.FirewallManagerImpl$g) self).apps;
                        o2 = api.java.lang.Integer.valueOf(arg2);
                        o2 = api.m6.Tuples$t.a(packageName, o2);
                        ((api.java.util.HashSet) o1).add(o2);
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        packageName = api.m6.Tuples$t.a(packageName, oA2);
                        l1 = 60000L;
                        ((api.F.FirewallManagerImpl$g) self).e(packageName, l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        packageName = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) packageName;
            }
        }
    }

    /** c()Ljava/util/HashSet; */
    public static Object getApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl$g) self).apps;
        return o0;
    }

    /** d(I)Z */
    public static int d(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl$g) self).apps;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.F.FirewallManagerImpl$g) self).apps;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n.class);
                        o3 = ((api.m6.Tuples$n) o3).d();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                        i3 = ((api.java.lang.Number) o3).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i3 != uid) { block = 2; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    oA1 = caughtError;
                    block = 12; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    uid = 1;
                    block = 11; continue;
                case 10:
                    uid = 0;
                    oA1 = null;
                case 11:
                    bridge.Runtime.unlock(o0);
                    return uid;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** e(Lm6/n;J)V */
    public static void e(Object self, Object app, long delay) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.F.FirewallManagerImpl$g) self).b;
        o0 = api.F.FirewallManagerImpl.f2(o0);
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.F.FirewallManagerImpl$g$a.$allocate();
        o2 = ((api.F.FirewallManagerImpl$g) self).b;
        ((api.F.FirewallManagerImpl$g$a) o1).$init(self, app, o2);
        ((api.p2.WorkExecutor$O) o0).d(delay, o1);
        return;
    }
}
