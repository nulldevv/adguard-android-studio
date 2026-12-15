package lowered.androidx.tracing;

/** Trace.java (androidx.tracing.Trace) */
public final class Trace {
    public static final String TAG = "Trace";
    /** Ljava/lang/reflect/Method; */
    public static Object sAsyncTraceBeginMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sAsyncTraceEndMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sIsTagEnabledMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sTraceCounterMethod;
    public static long sTraceTagApp;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** beginAsyncSection(Ljava/lang/String;I)V */
    public static void beginAsyncSection(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.tracing.Trace.sAsyncTraceBeginMethod;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        api.androidx.tracing.TraceApi29Impl.beginAsyncSection(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    api.androidx.tracing.Trace.beginAsyncSectionFallback(arg1, arg2);
                    return;
            }
        }
    }

    /** beginAsyncSectionFallback(Ljava/lang/String;I)V */
    public static void beginAsyncSectionFallback(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "asyncTraceBegin";
                case 1:
                    try {
                        o1 = api.androidx.tracing.Trace.sAsyncTraceBeginMethod;
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.os.Trace.class;
                        o2 = api.java.lang.Long.TYPE;
                        o3 = api.java.lang.String.class;
                        o4 = api.java.lang.Integer.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getMethod(o0, o2);
                        api.androidx.tracing.Trace.sAsyncTraceBeginMethod = o1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.tracing.Trace.sAsyncTraceBeginMethod;
                        l2 = api.androidx.tracing.Trace.sTraceTagApp;
                        o2 = api.java.lang.Long.valueOf(l2);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o1).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    api.androidx.tracing.Trace.handleException(o0, arg1);
                case 7:
                    return;
            }
        }
    }

    /** beginSection(Ljava/lang/String;)V */
    public static void beginSection(Object arg1) throws Throwable {
        api.androidx.tracing.TraceApi18Impl.beginSection(arg1);
        return;
    }

    /** endAsyncSection(Ljava/lang/String;I)V */
    public static void endAsyncSection(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.tracing.Trace.sAsyncTraceEndMethod;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        api.androidx.tracing.TraceApi29Impl.endAsyncSection(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    api.androidx.tracing.Trace.endAsyncSectionFallback(arg1, arg2);
                    return;
            }
        }
    }

    /** endAsyncSectionFallback(Ljava/lang/String;I)V */
    public static void endAsyncSectionFallback(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "asyncTraceEnd";
                case 1:
                    try {
                        o1 = api.androidx.tracing.Trace.sAsyncTraceEndMethod;
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.os.Trace.class;
                        o2 = api.java.lang.Long.TYPE;
                        o3 = api.java.lang.String.class;
                        o4 = api.java.lang.Integer.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getMethod(o0, o2);
                        api.androidx.tracing.Trace.sAsyncTraceEndMethod = o1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.tracing.Trace.sAsyncTraceEndMethod;
                        l2 = api.androidx.tracing.Trace.sTraceTagApp;
                        o2 = api.java.lang.Long.valueOf(l2);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o1).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    api.androidx.tracing.Trace.handleException(o0, arg1);
                case 7:
                    return;
            }
        }
    }

    /** endSection()V */
    public static void endSection() throws Throwable {
        api.androidx.tracing.TraceApi18Impl.endSection();
        return;
    }

    /** handleException(Ljava/lang/String;Ljava/lang/Exception;)V */
    public static void handleException(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Throwable) arg2).getCause();
                    iA1 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 3:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unable to call ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " via reflection";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "Trace";
                    api.android.util.Log.v(o0, arg1, arg2);
                    return;
            }
        }
    }

    /** isEnabled()Z */
    public static int isEnabled() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.tracing.Trace.sIsTagEnabledMethod;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        i0 = api.androidx.tracing.a.a();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return i0;
                case 3:
                    i0 = api.androidx.tracing.Trace.isEnabledFallback();
                    return i0;
            }
        }
    }

    /** isEnabledFallback()Z */
    public static int isEnabledFallback() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "isTagEnabled";
                    o1 = api.android.os.Trace.class;
                case 1:
                    try {
                        o2 = api.androidx.tracing.Trace.sIsTagEnabledMethod;
                        i3 = 0;
                        o3 = null;
                        if (o2 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = "TRACE_TAG_APP";
                        o2 = ((api.java.lang.Class) o1).getField(o2);
                        l4 = ((api.java.lang.reflect.Field) o2).getLong(o3);
                        api.androidx.tracing.Trace.sTraceTagApp = l4;
                        o2 = api.java.lang.Long.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o1 = ((api.java.lang.Class) o1).getMethod(o0, o2);
                        api.androidx.tracing.Trace.sIsTagEnabledMethod = o1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.tracing.Trace.sIsTagEnabledMethod;
                        l4 = api.androidx.tracing.Trace.sTraceTagApp;
                        o2 = api.java.lang.Long.valueOf(l4);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        o1 = ((api.java.lang.reflect.Method) o1).invoke(o3, o2);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o1).booleanValue();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return i0;
                case 6:
                    api.androidx.tracing.Trace.handleException(o0, o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** setCounter(Ljava/lang/String;I)V */
    public static void setCounter(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.tracing.Trace.sTraceCounterMethod;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        api.androidx.tracing.TraceApi29Impl.setCounter(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    api.androidx.tracing.Trace.setCounterFallback(arg1, arg2);
                    return;
            }
        }
    }

    /** setCounterFallback(Ljava/lang/String;I)V */
    public static void setCounterFallback(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "traceCounter";
                case 1:
                    try {
                        o1 = api.androidx.tracing.Trace.sTraceCounterMethod;
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.os.Trace.class;
                        o2 = api.java.lang.Long.TYPE;
                        o3 = api.java.lang.String.class;
                        o4 = api.java.lang.Integer.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getMethod(o0, o2);
                        api.androidx.tracing.Trace.sTraceCounterMethod = o1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.tracing.Trace.sTraceCounterMethod;
                        l2 = api.androidx.tracing.Trace.sTraceTagApp;
                        o2 = api.java.lang.Long.valueOf(l2);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o1).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    api.androidx.tracing.Trace.handleException(o0, arg1);
                case 7:
                    return;
            }
        }
    }
}
