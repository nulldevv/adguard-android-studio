package lowered.z2;

/** z2.m */
public final class m {
    /** Lz2/m$a; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    /** Landroid/content/Context; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Ljava/util/concurrent/CopyOnWriteArraySet; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** Landroid/net/ConnectivityManager$NetworkCallback; */
    public Object e;
    /** Lz2/j; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z2.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z2.m$a) o0).$init(o1);
        api.z2.m.g = o0;
        o0 = api.F2.q.a;
        o1 = api.z2.m.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.z2.m.h = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z2.m) self).a = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.z2.m) self).b = arg1;
        arg1 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) arg1).$init();
        ((api.z2.m) self).c = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.z2.m) self).d = arg1;
        arg1 = api.z2.j$a.a;
        ((api.z2.m) self).f = arg1;
        return;
    }

    /** b(Lz2/m;Landroid/net/Network;Lz2/j;)Lz2/j; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.z2.m) arg1).f(arg2, arg3);
        return arg1;
    }

    /** c(Lz2/m;Lz2/j;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.z2.m) arg1).h(arg2);
        return;
    }

    /** d(Lz2/m;Landroid/net/LinkProperties;)Lz2/j; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.z2.m) arg1).i(arg2);
        return arg1;
    }

    /** a(Lz2/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.z2.m) self).c;
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).add(arg1);
        return;
    }

    /** e()Lz2/j; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.m) self).d;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z2.j.class);
                    i3 = (o3 instanceof api.z2.j$c ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.z2.j.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.z2.m) self).d;
                    o0 = ((api.java.util.HashMap) o0).values();
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = api.n6.q.n0(o0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.z2.j.class);
                case 7:
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.z2.j$a.a;
                case 9:
                    return o2;
            }
        }
    }

    /** f(Landroid/net/Network;Lz2/j;)Lz2/j; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.m) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.z2.m) self).e;
                        i2 = 0;
                        o2 = null;
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        if (arg2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = api.z2.j$a.a;
                        i1 = api.kotlin.jvm.internal.p.a(arg2, o1);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg2 = ((api.z2.m) self).d;
                        ((api.java.util.HashMap) arg2).remove(arg1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.z2.m) self).d;
                        ((api.java.util.HashMap) o1).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.z2.m) self).e();
                        arg2 = ((api.z2.m) self).f;
                        iA2 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                        if (iA2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.z2.m) self).f = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    o2 = arg1;
                case 13:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Landroid/net/ConnectivityManager; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.z2.m) self).a;
        o1 = api.android.net.ConnectivityManager.class;
        o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.android.net.ConnectivityManager.class);
        return o0;
    }

    /** getState()Lz2/j; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.m) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.z2.m) self).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** h(Lz2/j;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z2.m.h;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Private DNS state changed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).debug(o1);
                    o0 = ((api.z2.m) self).c;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z2.k.class);
                    ((api.z2.k) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** i(Landroid/net/LinkProperties;)Lz2/j; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.net.LinkProperties) arg1).isPrivateDnsActive();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.z2.j$a.a;
                    block = 5; continue;
                case 2:
                    arg1 = ((api.android.net.LinkProperties) arg1).getPrivateDnsServerName();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.z2.j$c.$allocate();
                    ((api.z2.j$c) o0).$init(arg1);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    arg1 = api.z2.j$b.a;
                case 5:
                    return arg1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.m) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.n2.a.a;
                        i2 = ((api.n2.a) o1).e();
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.z2.m.h;
                        o1 = ((api.n2.a) o1).b();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Private DNS is not tracked on ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.n) o2).info(o1);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.z2.m) self).e;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.z2.m.h;
                        o2 = "Network callback has been registered, do nothing";
                        ((api.F2.n) o1).debug(o2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.z2.m) self).g();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    try {
                        o2 = api.android.net.NetworkRequest$Builder.$allocate();
                        ((api.android.net.NetworkRequest$Builder) o2).$init();
                        i3 = 12;
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).addCapability(i3);
                        i3 = 13;
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).addCapability(i3);
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).build();
                        o3 = api.z2.m$b.$allocate();
                        ((api.z2.m$b) o3).$init(self);
                        ((api.z2.m) self).e = o3;
                        o4 = api.m6.E.a;
                        ((api.android.net.ConnectivityManager) o1).registerNetworkCallback(o2, o3);
                        o1 = api.z2.m.h;
                        o2 = "Private DNS watcher has started";
                        ((api.F2.n) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o1 = caughtError;
                case 12:
                    try {
                        o2 = api.z2.m.h;
                        o3 = "Failed to register network callback";
                        ((api.F2.n) o2).warn(o3, o1);
                        i1 = 0;
                        o1 = null;
                        ((api.z2.m) self).e = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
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
