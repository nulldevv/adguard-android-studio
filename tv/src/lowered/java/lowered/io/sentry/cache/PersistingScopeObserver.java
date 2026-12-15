package lowered.io.sentry.cache;

/** PersistingScopeObserver.java (io.sentry.cache.q) */
public final class PersistingScopeObserver {
    /** Lio/sentry/q2; */
    public Object a;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ScopeObserverAdapter) self).$init();
        ((api.io.sentry.cache.PersistingScopeObserver) self).a = arg1;
        return;
    }

    /** B(Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.io.sentry.cache.PersistingScopeObserver.C(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** C(Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Class;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object C(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ".scope-cache";
        arg1 = api.io.sentry.cache.CacheUtils.c(arg1, o0, arg2, arg3, arg4);
        return arg1;
    }

    /** E(Lio/sentry/q2;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ".scope-cache";
        api.io.sentry.cache.CacheUtils.d(arg1, arg2, o0, arg3);
        return;
    }

    /** j(Lio/sentry/cache/q;Ljava/lang/Runnable;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).t(arg2);
        return;
    }

    /** k(Lio/sentry/cache/q;Lio/sentry/L2;Lio/sentry/V;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).z(arg2, arg3);
        return;
    }

    /** m(Lio/sentry/cache/q;Lio/sentry/protocol/r;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).x(arg2);
        return;
    }

    /** n(Lio/sentry/cache/q;Ljava/util/Map;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).y(arg2);
        return;
    }

    /** o(Lio/sentry/cache/q;Ljava/lang/String;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).A(arg2);
        return;
    }

    /** p(Lio/sentry/cache/q;Lio/sentry/protocol/c;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).v(arg2);
        return;
    }

    /** q(Lio/sentry/cache/q;Ljava/util/Map;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).w(arg2);
        return;
    }

    /** r(Lio/sentry/cache/q;Ljava/util/Collection;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.cache.PersistingScopeObserver) arg1).u(arg2);
        return;
    }

    /** A(Ljava/lang/String;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transaction.json";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.cache.PersistingScopeObserver) self).s(o0);
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** D(Ljava/lang/Runnable;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    o0 = ((api.java.lang.Thread) o0).getName();
                    o1 = "SentryExecutor";
                    i0 = ((api.java.lang.String) o0).contains(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Runnable) arg1).run();
                    return;
                case 2:
                    try {
                        o0 = ((api.io.sentry.cache.PersistingScopeObserver) self).a;
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.cache.o.$allocate();
                        ((api.io.sentry.cache.o) o1).$init(self, arg1);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.cache.PersistingScopeObserver) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Serialization task could not be scheduled";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 5:
                    return;
            }
        }
    }

    /** F(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.cache.PersistingScopeObserver) self).a;
        api.io.sentry.cache.PersistingScopeObserver.E(o0, arg1, arg2);
        return;
    }

    /** c(Ljava/util/Map;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.i.$allocate();
        ((api.io.sentry.cache.i) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** d(Lio/sentry/protocol/r;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.m.$allocate();
        ((api.io.sentry.cache.m) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** e(Ljava/util/Collection;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.l.$allocate();
        ((api.io.sentry.cache.l) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** f(Ljava/util/Map;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.k.$allocate();
        ((api.io.sentry.cache.k) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** g(Lio/sentry/L2;Lio/sentry/V;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.p.$allocate();
        ((api.io.sentry.cache.p) o0).$init(self, arg1, arg2);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** h(Lio/sentry/protocol/c;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.j.$allocate();
        ((api.io.sentry.cache.j) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.cache.n.$allocate();
        ((api.io.sentry.cache.n) o0).$init(self, arg1);
        ((api.io.sentry.cache.PersistingScopeObserver) self).D(o0);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.cache.PersistingScopeObserver) self).a;
        o1 = ".scope-cache";
        api.io.sentry.cache.CacheUtils.a(o0, o1, arg1);
        return;
    }

    /** t(Ljava/lang/Runnable;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.cache.PersistingScopeObserver) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Serialization task failed";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 3:
                    return;
            }
        }
    }

    /** u(Ljava/util/Collection;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "breadcrumbs.json";
        ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
        return;
    }

    /** v(Lio/sentry/protocol/c;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "contexts.json";
        ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
        return;
    }

    /** w(Ljava/util/Map;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "extras.json";
        ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
        return;
    }

    /** x(Lio/sentry/protocol/r;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "replay.json";
        ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
        return;
    }

    /** y(Ljava/util/Map;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tags.json";
        ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
        return;
    }

    /** z(Lio/sentry/L2;Lio/sentry/V;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "trace.json";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.IScope) arg2).m();
                    arg1 = ((api.io.sentry.PropagationContext) arg1).h();
                    ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.cache.PersistingScopeObserver) self).F(arg1, o0);
                case 3:
                    return;
            }
        }
    }
}
