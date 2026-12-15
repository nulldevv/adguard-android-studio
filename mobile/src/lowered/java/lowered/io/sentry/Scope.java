package lowered.io.sentry;

/** Scope.java (io.sentry.e1) */
public final class Scope {
    /** Lio/sentry/h2; */
    public Object a;
    /** Lio/sentry/b0; */
    public Object b;
    public String c;
    /** Lio/sentry/protocol/B; */
    public Object d;
    public String e;
    /** Lio/sentry/protocol/m; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** Ljava/util/Queue; */
    public Object h;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Lio/sentry/q2; */
    public Object l;
    /** Lio/sentry/F2; */
    public volatile Object m;
    /** Ljava/lang/Object; */
    public Object n;
    /** Ljava/lang/Object; */
    public Object o;
    /** Ljava/lang/Object; */
    public Object p;
    /** Lio/sentry/protocol/c; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    /** Lio/sentry/X0; */
    public Object s;
    /** Lio/sentry/protocol/r; */
    public Object t;

    /** <init>(Lio/sentry/e1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.Scope) self).g = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.Scope) self).i = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.Scope) self).j = o0;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.Scope) self).k = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.Scope) self).n = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.Scope) self).o = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.Scope) self).p = o0;
                    o0 = api.io.sentry.protocol.Contexts.$allocate();
                    ((api.io.sentry.protocol.Contexts) o0).$init();
                    ((api.io.sentry.Scope) self).q = o0;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.Scope) self).r = o0;
                    o0 = api.io.sentry.protocol.SentryId.i;
                    ((api.io.sentry.Scope) self).t = o0;
                    o0 = ((api.io.sentry.Scope) arg1).b;
                    ((api.io.sentry.Scope) self).b = o0;
                    o0 = ((api.io.sentry.Scope) arg1).c;
                    ((api.io.sentry.Scope) self).c = o0;
                    o0 = ((api.io.sentry.Scope) arg1).m;
                    ((api.io.sentry.Scope) self).m = o0;
                    o0 = ((api.io.sentry.Scope) arg1).l;
                    ((api.io.sentry.Scope) self).l = o0;
                    o0 = ((api.io.sentry.Scope) arg1).a;
                    ((api.io.sentry.Scope) self).a = o0;
                    o0 = ((api.io.sentry.Scope) arg1).d;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.io.sentry.protocol.User.$allocate();
                    ((api.io.sentry.protocol.User) o2).$init(o0);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.io.sentry.Scope) self).d = o2;
                    o0 = ((api.io.sentry.Scope) arg1).e;
                    ((api.io.sentry.Scope) self).e = o0;
                    o0 = ((api.io.sentry.Scope) arg1).t;
                    ((api.io.sentry.Scope) self).t = o0;
                    o0 = ((api.io.sentry.Scope) arg1).f;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.io.sentry.protocol.Request.$allocate();
                    ((api.io.sentry.protocol.Request) o1).$init(o0);
                case 5:
                    ((api.io.sentry.Scope) self).f = o1;
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.Scope) arg1).g;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.io.sentry.Scope) self).g = o0;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    o1 = ((api.io.sentry.Scope) arg1).k;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init(o1);
                    ((api.io.sentry.Scope) self).k = o0;
                    o0 = ((api.io.sentry.Scope) arg1).h;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.io.sentry.Breadcrumb[i1];
                    o0 = ((api.java.util.Collection) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.Breadcrumb[].class);
                    o2 = ((api.io.sentry.Scope) arg1).l;
                    i2 = ((api.io.sentry.SentryOptions) o2).getMaxBreadcrumbs();
                    o2 = ((api.io.sentry.Scope) self).F(i2);
                    i3 = java.lang.reflect.Array.getLength(o0);
                case 6:
                    if (i1 >= i3) { block = 8; continue; }
                case 7:
                    o4 = ((Object[]) o0)[i1];
                    o5 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o5).$init$2(o4);
                    ((api.java.util.Queue) o2).add(o5);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    ((api.io.sentry.Scope) self).h = o2;
                    o0 = ((api.io.sentry.Scope) arg1).i;
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    if (o2 == null) { block = 9; continue; }
                case 11:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 9; continue;
                case 12:
                    ((api.io.sentry.Scope) self).i = o1;
                    o0 = ((api.io.sentry.Scope) arg1).j;
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 16; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    if (o2 == null) { block = 13; continue; }
                case 15:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 13; continue;
                case 16:
                    ((api.io.sentry.Scope) self).j = o1;
                    o0 = api.io.sentry.protocol.Contexts.$allocate();
                    o1 = ((api.io.sentry.Scope) arg1).q;
                    ((api.io.sentry.protocol.Contexts) o0).$init(o1);
                    ((api.io.sentry.Scope) self).q = o0;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    o1 = ((api.io.sentry.Scope) arg1).r;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init(o1);
                    ((api.io.sentry.Scope) self).r = o0;
                    o0 = api.io.sentry.PropagationContext.$allocate();
                    arg1 = ((api.io.sentry.Scope) arg1).s;
                    ((api.io.sentry.PropagationContext) o0).$init(arg1);
                    ((api.io.sentry.Scope) self).s = o0;
                    return;
            }
        }
    }

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.Scope) self).g = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.Scope) self).i = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.Scope) self).j = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.Scope) self).k = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.Scope) self).n = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.Scope) self).o = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.Scope) self).p = o0;
        o0 = api.io.sentry.protocol.Contexts.$allocate();
        ((api.io.sentry.protocol.Contexts) o0).$init();
        ((api.io.sentry.Scope) self).q = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.Scope) self).r = o0;
        o0 = api.io.sentry.protocol.SentryId.i;
        ((api.io.sentry.Scope) self).t = o0;
        o0 = "SentryOptions is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.Scope) self).l = arg1;
        iA1 = ((api.io.sentry.SentryOptions) arg1).getMaxBreadcrumbs();
        arg1 = ((api.io.sentry.Scope) self).F(iA1);
        ((api.io.sentry.Scope) self).h = arg1;
        arg1 = api.io.sentry.PropagationContext.$allocate();
        ((api.io.sentry.PropagationContext) arg1).$init();
        ((api.io.sentry.Scope) self).s = arg1;
        return;
    }

    /** A()Lio/sentry/protocol/m; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).f;
        return o0;
    }

    /** B()Ljava/util/List; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).k;
        return o0;
    }

    /** C()Ljava/lang/String; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.ITransaction) o0).getName();
                    block = 3; continue;
                case 2:
                    o0 = ((api.io.sentry.Scope) self).c;
                case 3:
                    return o0;
            }
        }
    }

    /** D(Lio/sentry/X0;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.Scope) self).s = arg1;
                    arg1 = ((api.io.sentry.PropagationContext) arg1).h();
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o1).g(arg1, self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).h;
                    ((api.java.util.Collection) o0).clear();
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    o2 = ((api.io.sentry.Scope) self).h;
                    ((api.io.sentry.IScopeObserver) o1).e(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** F(I)Ljava/util/Queue; */
    public static Object F(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.CircularFifoQueue.$allocate();
                    ((api.io.sentry.CircularFifoQueue) o0).$init(arg1);
                    oA1 = api.io.sentry.SynchronizedQueue.c(o0);
                    block = 3; continue;
                case 2:
                    oA1 = api.io.sentry.DisabledQueue.$allocate();
                    ((api.io.sentry.DisabledQueue) oA1).$init();
                    oA1 = api.io.sentry.SynchronizedQueue.c(oA1);
                case 3:
                    return oA1;
            }
        }
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).j;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o1).a(arg1, arg2);
                    o2 = ((api.io.sentry.Scope) self).j;
                    ((api.io.sentry.IScopeObserver) o1).f(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).i;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o1).b(arg1, arg2);
                    o2 = ((api.io.sentry.Scope) self).i;
                    ((api.io.sentry.IScopeObserver) o1).c(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).r;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.Scope) self).a = o0;
        ((api.io.sentry.Scope) self).d = o0;
        ((api.io.sentry.Scope) self).f = o0;
        ((api.io.sentry.Scope) self).e = o0;
        o0 = ((api.io.sentry.Scope) self).g;
        ((api.java.util.List) o0).clear();
        ((api.io.sentry.Scope) self).E();
        o0 = ((api.io.sentry.Scope) self).i;
        ((api.java.util.Map) o0).clear();
        o0 = ((api.io.sentry.Scope) self).j;
        ((api.java.util.Map) o0).clear();
        o0 = ((api.io.sentry.Scope) self).k;
        ((api.java.util.List) o0).clear();
        ((api.io.sentry.Scope) self).e();
        ((api.io.sentry.Scope) self).c();
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).j();
        return o0;
    }

    /** d(Lio/sentry/protocol/r;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.Scope) self).t = arg1;
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o1).d(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).o;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.io.sentry.Scope) self).b = o1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    ((api.io.sentry.Scope) self).c = o1;
                    o0 = ((api.io.sentry.Scope) self).l;
                    o0 = ((api.io.sentry.SentryOptions) o0).getScopeObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o2).i(o1);
                    ((api.io.sentry.IScopeObserver) o2).g(o1, self);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** f()Lio/sentry/F2; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).m;
        return o0;
    }

    /** g()Ljava/util/Queue; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).h;
        return o0;
    }

    /** getExtras()Ljava/util/Map; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).j;
        return o0;
    }

    /** getLevel()Lio/sentry/h2; */
    public static Object getLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).a;
        return o0;
    }

    /** h(Lio/sentry/e;Lio/sentry/C;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) arg2).$init();
                case 4:
                    arg2 = ((api.io.sentry.Scope) self).l;
                    ((api.io.sentry.SentryOptions) arg2).getBeforeBreadcrumb();
                    arg2 = ((api.io.sentry.Scope) self).h;
                    ((api.java.util.Queue) arg2).add(arg1);
                    arg2 = ((api.io.sentry.Scope) self).l;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getScopeObservers();
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o0).l(arg1);
                    o1 = ((api.io.sentry.Scope) self).h;
                    ((api.io.sentry.IScopeObserver) o0).e(o1);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** i()Lio/sentry/a0; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.io.sentry.ITransaction) o0).l();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }

    /** j()Lio/sentry/V; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Scope.$allocate();
        ((api.io.sentry.Scope) o0).$init$2(self);
        return o0;
    }

    /** k()Lio/sentry/b0; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).b;
        return o0;
    }

    /** l()Lio/sentry/protocol/r; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).t;
        return o0;
    }

    /** m()Lio/sentry/X0; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).s;
        return o0;
    }

    /** n()Lio/sentry/F2; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).n;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        i2 = 0;
                        o2 = null;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        ((api.io.sentry.Session) o1).c();
                        o1 = ((api.io.sentry.Scope) self).m;
                        o1 = ((api.io.sentry.Session) o1).b();
                        ((api.io.sentry.Scope) self).m = o2;
                        o2 = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** o(Lio/sentry/e1$b;)Lio/sentry/F2; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).n;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        ((api.io.sentry.Scope$b) arg1).a(o1);
                        arg1 = ((api.io.sentry.Scope) self).m;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.io.sentry.Scope) self).m;
                        arg1 = ((api.io.sentry.Session) arg1).b();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** p()Lio/sentry/e1$d; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).n;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        ((api.io.sentry.Session) o1).c();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.Scope) self).m;
                        o2 = ((api.io.sentry.Scope) self).l;
                        o2 = ((api.io.sentry.SentryOptions) o2).getRelease();
                        i3 = 0;
                        o3 = null;
                        if (o2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.io.sentry.Session.$allocate();
                        o4 = ((api.io.sentry.Scope) self).l;
                        o4 = ((api.io.sentry.SentryOptions) o4).getDistinctId();
                        o5 = ((api.io.sentry.Scope) self).d;
                        o6 = ((api.io.sentry.Scope) self).l;
                        o6 = ((api.io.sentry.SentryOptions) o6).getEnvironment();
                        o7 = ((api.io.sentry.Scope) self).l;
                        o7 = ((api.io.sentry.SentryOptions) o7).getRelease();
                        ((api.io.sentry.Session) o2).$init(o4, o5, o6, o7);
                        ((api.io.sentry.Scope) self).m = o2;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.io.sentry.Session) o1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.io.sentry.Scope$d.$allocate();
                        o2 = ((api.io.sentry.Scope) self).m;
                        o2 = ((api.io.sentry.Session) o2).b();
                        ((api.io.sentry.Scope$d) o1).$init(o2, o3);
                        o3 = o1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.io.sentry.Scope) self).l;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Release is not set on SentryOptions. Session could not be started";
                        i5 = 0;
                        o5 = null;
                        o5 = new api.java.lang.Object[i5];
                        ((api.io.sentry.ILogger) o1).c(o2, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) o1;
            }
        }
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.Scope) self).e = arg1;
                    o0 = ((api.io.sentry.Scope) self).t();
                    o1 = ((api.io.sentry.protocol.Contexts) o0).a();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.io.sentry.protocol.App.$allocate();
                    ((api.io.sentry.protocol.App) o1).$init();
                    ((api.io.sentry.protocol.Contexts) o0).f(o1);
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.protocol.App) o1).u(arg1);
                    block = 5; continue;
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 1;
                    ((api.java.util.ArrayList) o2).$init(i3);
                    ((api.java.util.List) o2).add(arg1);
                    ((api.io.sentry.protocol.App) o1).u(o2);
                case 5:
                    arg1 = ((api.io.sentry.Scope) self).l;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getScopeObservers();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IScopeObserver.class);
                    ((api.io.sentry.IScopeObserver) o1).h(o0);
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** r()Ljava/util/Map; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).i;
        o0 = api.io.sentry.util.CollectionUtils.d(o0);
        return o0;
    }

    /** s()Ljava/util/List; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        o1 = ((api.io.sentry.Scope) self).r;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init(o1);
        return o0;
    }

    /** t()Lio/sentry/protocol/c; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).q;
        return o0;
    }

    /** u(Lio/sentry/e1$a;)Lio/sentry/X0; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).p;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.Scope) self).s;
                        ((api.io.sentry.Scope$a) arg1).a(o1);
                        arg1 = api.io.sentry.PropagationContext.$allocate();
                        o1 = ((api.io.sentry.Scope) self).s;
                        ((api.io.sentry.PropagationContext) arg1).$init(o1);
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).e;
        return o0;
    }

    /** w(Lio/sentry/e1$c;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).o;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.Scope) self).b;
                        ((api.io.sentry.Scope$c) arg1).a(o1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Lio/sentry/b0;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Scope) self).o;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.io.sentry.Scope) self).b = arg1;
                        o1 = ((api.io.sentry.Scope) self).l;
                        o1 = ((api.io.sentry.SentryOptions) o1).getScopeObservers();
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.io.sentry.IScopeObserver.class);
                        if (arg1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.io.sentry.ITransaction) arg1).getName();
                        ((api.io.sentry.IScopeObserver) o2).i(o3);
                        o3 = ((api.io.sentry.ISpan) arg1).q();
                        ((api.io.sentry.IScopeObserver) o2).g(o3, self);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                        ((api.io.sentry.IScopeObserver) o2).i(o3);
                        ((api.io.sentry.IScopeObserver) o2).g(o3, self);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** y()Ljava/util/List; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).g;
        return o0;
    }

    /** z()Lio/sentry/protocol/B; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Scope) self).d;
        return o0;
    }
}
