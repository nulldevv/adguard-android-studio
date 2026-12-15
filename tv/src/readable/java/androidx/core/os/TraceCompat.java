package androidx.core.os;

import android.os.Trace;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.os.TraceCompat$Api29Impl;
import java.lang.reflect.Method;

@java.lang.Deprecated
public final class TraceCompat {
    private static final String TAG = "TraceCompat";
    private static Method sAsyncTraceBeginMethod;
    private static Method sAsyncTraceEndMethod;
    private static Method sIsTagEnabledMethod;
    private static Method sTraceCounterMethod;
    private static long sTraceTagApp;

    static {
        if (VERSION.SDK_INT < 29) {
            try {
                sTraceTagApp = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class type = long.class;
                sIsTagEnabledMethod = Trace.class.getMethod("isTagEnabled", type);
                Class type2 = int.class;
                sAsyncTraceBeginMethod = Trace.class.getMethod("asyncTraceBegin", type, String.class, type2);
                sAsyncTraceEndMethod = Trace.class.getMethod("asyncTraceEnd", type, String.class, type2);
                sTraceCounterMethod = Trace.class.getMethod("traceCounter", type, String.class, type2);
            } catch (Exception error) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", error);
            }
        }
    }

    private TraceCompat() {
    }

    public static void beginAsyncSection(String text, int number) {
        if (VERSION.SDK_INT >= 29) {
            TraceCompat$Api29Impl.beginAsyncSection(text, number);
        } else {
            try {
                sAsyncTraceBeginMethod.invoke(null, sTraceTagApp, text, number);
            } catch (Exception error) {
                Log.v("TraceCompat", "Unable to invoke asyncTraceBegin() via reflection.");
            }
        }
    }

    public static void beginSection(String text) {
        Trace.beginSection(text);
    }

    public static void endAsyncSection(String text, int number) {
        if (VERSION.SDK_INT >= 29) {
            TraceCompat$Api29Impl.endAsyncSection(text, number);
        } else {
            try {
                sAsyncTraceEndMethod.invoke(null, sTraceTagApp, text, number);
            } catch (Exception error) {
                Log.v("TraceCompat", "Unable to invoke endAsyncSection() via reflection.");
            }
        }
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static boolean isEnabled() {
        if (VERSION.SDK_INT >= 29) {
            return TraceCompat$Api29Impl.isEnabled();
        } else {
            try {
                return (Boolean)sIsTagEnabledMethod.invoke(null, sTraceTagApp);
            } catch (Exception error) {
                Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
                return false;
            }
        }
    }

    public static void setCounter(String text, int number) {
        if (VERSION.SDK_INT >= 29) {
            TraceCompat$Api29Impl.setCounter(text, number);
        } else {
            try {
                sTraceCounterMethod.invoke(null, sTraceTagApp, text, number);
            } catch (Exception error) {
                Log.v("TraceCompat", "Unable to invoke traceCounter() via reflection.");
            }
        }
    }
}
