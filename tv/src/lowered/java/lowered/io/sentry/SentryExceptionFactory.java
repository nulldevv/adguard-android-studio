package lowered.io.sentry;

/** SentryExceptionFactory.java (io.sentry.b2) */
public final class SentryExceptionFactory {
    /** Lio/sentry/w2; */
    public Object a;

    /** <init>(Lio/sentry/w2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "The SentryStackTraceFactory is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryStackTraceFactory.class);
        ((api.io.sentry.SentryExceptionFactory) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/Throwable;)Ljava/util/Deque; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i11 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                case 1:
                    if (arg1 == null) { block = 10; continue; }
                case 2:
                    i2 = ((api.java.util.Set) o1).add(arg1);
                    if (i2 == 0) { block = 10; continue; }
                case 3:
                    i2 = (arg1 instanceof api.io.sentry.exception.ExceptionMechanismException ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.exception.ExceptionMechanismException.class);
                    o2 = ((api.io.sentry.exception.ExceptionMechanismException) arg1).a();
                    o4 = ((api.io.sentry.exception.ExceptionMechanismException) arg1).c();
                    o5 = ((api.io.sentry.exception.ExceptionMechanismException) arg1).b();
                    iA1 = ((api.io.sentry.exception.ExceptionMechanismException) arg1).d();
                    i11 = iA1;
                    o8 = o2;
                    arg1 = o4;
                    block = 6; continue;
                case 5:
                    o5 = api.java.lang.Thread.currentThread();
                    i2 = 0;
                    o2 = null;
                    o8 = o2;
                    i11 = i3;
                case 6:
                    if (o8 == null) { block = 9; continue; }
                case 7:
                    o2 = api.java.lang.Boolean.FALSE;
                    o4 = ((api.io.sentry.protocol.Mechanism) o8).h();
                    i2 = ((api.java.lang.Boolean) o2).$equals(o4);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i3 = 1;
                case 9:
                    o2 = ((api.io.sentry.SentryExceptionFactory) self).a;
                    o4 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    o10 = ((api.io.sentry.SentryStackTraceFactory) o2).e(o4, i3);
                    l2 = ((api.java.lang.Thread) o5).getId();
                    o9 = api.java.lang.Long.valueOf(l2);
                    o6 = self;
                    o7 = arg1;
                    o2 = ((api.io.sentry.SentryExceptionFactory) o6).b(o7, o8, o9, o10, i11);
                    ((api.java.util.Deque) o0).addFirst(o2);
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 1; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/Throwable;Lio/sentry/protocol/i;Ljava/lang/Long;Ljava/util/List;Z)Lio/sentry/protocol/q; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getPackage();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = api.io.sentry.protocol.SentryException.$allocate();
                    ((api.io.sentry.protocol.SentryException) o2).$init();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = ((api.java.lang.Package) o0).getName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ".";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o4 = "";
                    o1 = ((api.java.lang.String) o1).replace(o3, o4);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Package) o0).getName();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (arg4 == null) { block = 10; continue; }
                case 6:
                    i3 = ((api.java.util.List) arg4).isEmpty();
                    if (i3 != 0) { block = 10; continue; }
                case 7:
                    o3 = api.io.sentry.protocol.SentryStackTrace.$allocate();
                    ((api.io.sentry.protocol.SentryStackTrace) o3).$init(arg4);
                    if (arg5 == 0) { block = 9; continue; }
                case 8:
                    arg4 = api.java.lang.Boolean.TRUE;
                    ((api.io.sentry.protocol.SentryStackTrace) o3).e(arg4);
                case 9:
                    ((api.io.sentry.protocol.SentryException) o2).n(o3);
                case 10:
                    ((api.io.sentry.protocol.SentryException) o2).o(arg3);
                    ((api.io.sentry.protocol.SentryException) o2).p(o1);
                    ((api.io.sentry.protocol.SentryException) o2).l(arg2);
                    ((api.io.sentry.protocol.SentryException) o2).m(o0);
                    ((api.io.sentry.protocol.SentryException) o2).r(arg1);
                    return o2;
            }
        }
    }

    /** c(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryExceptionFactory) self).a(arg1);
        arg1 = ((api.io.sentry.SentryExceptionFactory) self).d(arg1);
        return arg1;
    }

    /** d(Ljava/util/Deque;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        return o0;
    }

    /** e(Lio/sentry/protocol/x;Lio/sentry/protocol/i;Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryThread) arg1).n();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    return arg1;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 1;
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o6 = ((api.io.sentry.protocol.SentryThread) arg1).l();
                    o7 = ((api.io.sentry.protocol.SentryStackTrace) o0).d();
                    i8 = 1;
                    o3 = self;
                    o4 = arg3;
                    o5 = arg2;
                    arg1 = ((api.io.sentry.SentryExceptionFactory) o3).b(o4, o5, o6, o7, i8);
                    ((api.java.util.List) o1).add(arg1);
                    return o1;
            }
        }
    }
}
