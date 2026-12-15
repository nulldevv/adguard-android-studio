package lowered.io.sentry.android.ndk;

/** NdkScopeObserver.java (io.sentry.android.ndk.f) */
public final class NdkScopeObserver {
    /** Lio/sentry/q2; */
    public Object a;
    /** Lio/sentry/android/ndk/b; */
    public Object b;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.ndk.NativeScope.$allocate();
        ((api.io.sentry.android.ndk.NativeScope) o0).$init();
        ((api.io.sentry.android.ndk.NdkScopeObserver) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/android/ndk/b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.io.sentry.ScopeObserverAdapter) self).$init();
        o0 = "The SentryOptions object is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.android.ndk.NdkScopeObserver) self).a = arg1;
        arg1 = "The NativeScope object is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.ndk.INativeScope.class);
        ((api.io.sentry.android.ndk.NdkScopeObserver) self).b = arg1;
        return;
    }

    /** j(Lio/sentry/android/ndk/f;Ljava/lang/String;Ljava/lang/String;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.ndk.NdkScopeObserver) arg1).o(arg2, arg3);
        return;
    }

    /** k(Lio/sentry/android/ndk/f;Lio/sentry/e;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.ndk.NdkScopeObserver) arg1).n(arg2);
        return;
    }

    /** m(Lio/sentry/android/ndk/f;Ljava/lang/String;Ljava/lang/String;)V */
    public static void m(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.ndk.NdkScopeObserver) arg1).p(arg2, arg3);
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.android.ndk.d.$allocate();
                        ((api.io.sentry.android.ndk.d) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Scope sync setExtra(%s) has an error.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o0).a(o1, arg2, o2, arg1);
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.android.ndk.e.$allocate();
                        ((api.io.sentry.android.ndk.e) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Scope sync setTag(%s) has an error.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o0).a(o1, arg2, o2, arg1);
                case 3:
                    return;
            }
        }
    }

    /** l(Lio/sentry/e;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.android.ndk.c.$allocate();
                        ((api.io.sentry.android.ndk.c) o1).$init(self, arg1);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Scope sync addBreadcrumb has an error.";
                    ((api.io.sentry.ILogger) o0).a(o1, arg1, o3, o2);
                case 3:
                    return;
            }
        }
    }

    /** n(Lio/sentry/e;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).i();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).i();
                    o0 = ((api.java.lang.Enum) o0).name();
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o2);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o1;
                case 3:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).k();
                    o7 = api.io.sentry.DateUtils.g(o0);
                case 4:
                    try {
                        o0 = ((api.io.sentry.Breadcrumb) arg1).h();
                        i2 = ((api.java.util.Map) o0).isEmpty();
                        if (i2 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                        o2 = ((api.io.sentry.SentryOptions) o2).getSerializer();
                        o1 = ((api.io.sentry.ISerializer) o2).f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    o8 = o1;
                    block = 10; continue;
                case 9:
                    o2 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).a;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    i5 = 0;
                    o5 = null;
                    o5 = new api.java.lang.Object[i5];
                    o6 = "Breadcrumb data is not serializable.";
                    ((api.io.sentry.ILogger) o2).a(o4, o0, o6, o5);
                    block = 8; continue;
                case 10:
                    o2 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).b;
                    o4 = ((api.io.sentry.Breadcrumb) arg1).j();
                    o5 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o6 = ((api.io.sentry.Breadcrumb) arg1).l();
                    ((api.io.sentry.android.ndk.INativeScope) o2).c(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).b;
        ((api.io.sentry.android.ndk.INativeScope) o0).a(arg1, arg2);
        return;
    }

    /** p(Ljava/lang/String;Ljava/lang/String;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.ndk.NdkScopeObserver) self).b;
        ((api.io.sentry.android.ndk.INativeScope) o0).b(arg1, arg2);
        return;
    }
}
