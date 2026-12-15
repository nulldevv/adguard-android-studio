package lowered.io.sentry;

/** SentryStackTraceFactory.java (io.sentry.w2) */
public final class SentryStackTraceFactory {
    /** Lio/sentry/q2; */
    public Object a;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.SentryStackTraceFactory) self).a = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/v;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.SentryStackTraceFactory.g(arg1);
        return iA0;
    }

    /** b(Lio/sentry/protocol/v;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.SentryStackTraceFactory.h(arg1);
        return iA0;
    }

    /** g(Lio/sentry/protocol/v;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.lang.Boolean.TRUE;
        arg1 = ((api.io.sentry.protocol.SentryStackFrame) arg1).s();
        iA0 = ((api.java.lang.Boolean) o0).$equals(arg1);
        return iA0;
    }

    /** h(Lio/sentry/protocol/v;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.protocol.SentryStackFrame) arg1).r();
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o2 = "sun.";
                    i2 = ((api.java.lang.String) arg1).startsWith(o2);
                    if (i2 != 0) { block = 5; continue; }
                case 2:
                    o2 = "java.";
                    i2 = ((api.java.lang.String) arg1).startsWith(o2);
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    o2 = "android.";
                    i2 = ((api.java.lang.String) arg1).startsWith(o2);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o2 = "com.android.";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o2);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    i1 = i0;
                case 6:
                    iA0 = i1 ^ 1;
                    return iA0;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Exception.$allocate();
        ((api.java.lang.Exception) o0).$init();
        o0 = ((api.io.sentry.SentryStackTraceFactory) self).d(o0);
        return o0;
    }

    /** d(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.io.sentry.SentryStackTraceFactory) self).e(arg1, i0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 2:
                    o0 = api.io.sentry.u2.$allocate();
                    ((api.io.sentry.u2) o0).$init();
                    o0 = api.io.sentry.util.CollectionUtils.b(arg1, o0);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.io.sentry.v2.$allocate();
                    ((api.io.sentry.v2) o0).$init();
                    arg1 = api.io.sentry.util.CollectionUtils.b(arg1, o0);
                    return arg1;
            }
        }
    }

    /** e([Ljava/lang/StackTraceElement;Z)Ljava/util/List; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 16; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= 0) { block = 16; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 15; continue; }
                case 4:
                    o3 = ((Object[]) arg1)[i2];
                    if (o3 == null) { block = 14; continue; }
                case 5:
                    o4 = ((api.java.lang.StackTraceElement) o3).getClassName();
                    if (arg2 != 0) { block = 10; continue; }
                case 6:
                    o5 = "io.sentry.";
                    i5 = ((api.java.lang.String) o4).startsWith(o5);
                    if (i5 == 0) { block = 10; continue; }
                case 7:
                    o5 = "io.sentry.samples.";
                    i5 = ((api.java.lang.String) o4).startsWith(o5);
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    o5 = "io.sentry.mobile.";
                    i5 = ((api.java.lang.String) o4).startsWith(o5);
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o5 = api.io.sentry.protocol.SentryStackFrame.$allocate();
                    ((api.io.sentry.protocol.SentryStackFrame) o5).$init();
                    o6 = ((api.io.sentry.SentryStackTraceFactory) self).f(o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o5).v(o6);
                    ((api.io.sentry.protocol.SentryStackFrame) o5).y(o4);
                    o4 = ((api.java.lang.StackTraceElement) o3).getMethodName();
                    ((api.io.sentry.protocol.SentryStackFrame) o5).u(o4);
                    o4 = ((api.java.lang.StackTraceElement) o3).getFileName();
                    ((api.io.sentry.protocol.SentryStackFrame) o5).t(o4);
                    i4 = ((api.java.lang.StackTraceElement) o3).getLineNumber();
                    if (i4 < 0) { block = 12; continue; }
                case 11:
                    i4 = ((api.java.lang.StackTraceElement) o3).getLineNumber();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o5).w(o4);
                case 12:
                    i3 = ((api.java.lang.StackTraceElement) o3).isNativeMethod();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.io.sentry.protocol.SentryStackFrame) o5).z(o3);
                    ((api.java.util.List) o0).add(o5);
                    i3 = ((api.java.util.List) o0).size();
                    i4 = 100;
                    if (i3 < i4) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 15:
                    api.java.util.Collections.reverse(o0);
                    block = 17; continue;
                case 16:
                    i0 = 0;
                    o0 = null;
                case 17:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = ((api.io.sentry.SentryStackTraceFactory) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getInAppIncludes();
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 7:
                    o0 = ((api.io.sentry.SentryStackTraceFactory) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getInAppExcludes();
                    o0 = ((api.java.util.List) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 10:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 12:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
            }
        }
    }
}
