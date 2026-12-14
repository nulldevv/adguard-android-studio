package lowered.androidx.core.os;

/** androidx.core.os.TraceCompat */
public final class TraceCompat {
    public static final String TAG = "TraceCompat";
    /** Ljava/lang/reflect/Method; */
    public static Object sAsyncTraceBeginMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sAsyncTraceEndMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sIsTagEnabledMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sTraceCounterMethod;
    public static long sTraceTagApp;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.class;
                    o1 = api.android.os.Trace.class;
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 >= i3) { block = 4; continue; }
                case 1:
                    try {
                        o2 = "TRACE_TAG_APP";
                        o2 = ((api.java.lang.Class) o1).getField(o2);
                        i3 = 0;
                        o3 = null;
                        l2 = ((api.java.lang.reflect.Field) o2).getLong(o3);
                        api.androidx.core.os.TraceCompat.sTraceTagApp = l2;
                        o2 = "isTagEnabled";
                        o3 = api.java.lang.Long.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o2 = ((api.java.lang.Class) o1).getMethod(o2, o4);
                        api.androidx.core.os.TraceCompat.sIsTagEnabledMethod = o2;
                        o2 = "asyncTraceBegin";
                        o4 = api.java.lang.Integer.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o1).getMethod(o2, o5);
                        api.androidx.core.os.TraceCompat.sAsyncTraceBeginMethod = o2;
                        o2 = "asyncTraceEnd";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o1).getMethod(o2, o5);
                        api.androidx.core.os.TraceCompat.sAsyncTraceEndMethod = o2;
                        o2 = "traceCounter";
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        o0 = ((api.java.lang.Class) o1).getMethod(o2, o0);
                        api.androidx.core.os.TraceCompat.sTraceCounterMethod = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "TraceCompat";
                    o2 = "Unable to initialize via reflection.";
                    api.android.util.Log.i(o1, o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** beginAsyncSection(Ljava/lang/String;I)V */
    public static void beginAsyncSection(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.os.TraceCompat$Api29Impl.beginAsyncSection(arg1, arg2);
                    block = 5; continue;
                case 2:
                    try {
                        o0 = api.androidx.core.os.TraceCompat.sAsyncTraceBeginMethod;
                        l1 = api.androidx.core.os.TraceCompat.sTraceTagApp;
                        o1 = api.java.lang.Long.valueOf(l1);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = "TraceCompat";
                    oA1 = "Unable to invoke asyncTraceBegin() via reflection.";
                    api.android.util.Log.v(arg1, oA1);
                case 5:
                    return;
            }
        }
    }

    /** beginSection(Ljava/lang/String;)V */
    public static void beginSection(Object arg1) throws Throwable {
        api.android.os.Trace.beginSection(arg1);
        return;
    }

    /** endAsyncSection(Ljava/lang/String;I)V */
    public static void endAsyncSection(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.os.TraceCompat$Api29Impl.endAsyncSection(arg1, arg2);
                    block = 5; continue;
                case 2:
                    try {
                        o0 = api.androidx.core.os.TraceCompat.sAsyncTraceEndMethod;
                        l1 = api.androidx.core.os.TraceCompat.sTraceTagApp;
                        o1 = api.java.lang.Long.valueOf(l1);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = "TraceCompat";
                    oA1 = "Unable to invoke endAsyncSection() via reflection.";
                    api.android.util.Log.v(arg1, oA1);
                case 5:
                    return;
            }
        }
    }

    /** endSection()V */
    public static void endSection() throws Throwable {
        api.android.os.Trace.endSection();
        return;
    }

    /** isEnabled()Z */
    public static int isEnabled() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.os.TraceCompat$Api29Impl.isEnabled();
                    return i0;
                case 2:
                    try {
                        o0 = api.androidx.core.os.TraceCompat.sIsTagEnabledMethod;
                        l1 = api.androidx.core.os.TraceCompat.sTraceTagApp;
                        o1 = api.java.lang.Long.valueOf(l1);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o2, o1);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return i0;
                case 4:
                    o0 = "TraceCompat";
                    o1 = "Unable to invoke isTagEnabled() via reflection.";
                    api.android.util.Log.v(o0, o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** setCounter(Ljava/lang/String;I)V */
    public static void setCounter(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    l0 = (long) arg2;
                    api.androidx.core.os.TraceCompat$Api29Impl.setCounter(arg1, l0);
                    block = 5; continue;
                case 2:
                    try {
                        o0 = api.androidx.core.os.TraceCompat.sTraceCounterMethod;
                        l1 = api.androidx.core.os.TraceCompat.sTraceTagApp;
                        o1 = api.java.lang.Long.valueOf(l1);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1, (api.java.lang.Object) oA1};
                        arg2 = 0;
                        oA1 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(oA1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = "TraceCompat";
                    oA1 = "Unable to invoke traceCounter() via reflection.";
                    api.android.util.Log.v(arg1, oA1);
                case 5:
                    return;
            }
        }
    }
}
